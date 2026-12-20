#!/usr/bin/env python3
"""Generate localized boss dialogue clips with ElevenLabs; API keys are read only from env."""
import json, os, pathlib, sys, urllib.request, urllib.error, subprocess

API_KEY=os.environ.get("ELEVENLABS_API_KEY","").strip()
DEFAULT=os.environ.get("ELEVENLABS_VOICE_ID","").strip()
MODEL=os.environ.get("ELEVENLABS_MODEL_ID","eleven_multilingual_v2")
if not API_KEY:
    sys.exit("Missing ELEVENLABS_API_KEY GitHub Secret. No files were generated.")

LINES={
"fallen_king":{
"az_az":"Diz çök, kiçik qəhrəman. Bu torpaqların sahibi qarşındadır. Mənim tacım min döyüşün külündən hazırlanıb. İndi sənin növbəndir.",
"tr_tr":"Diz çök, küçük kahraman. Bu toprakların sahibi karşında. Tacım bin savaşın külünden yapıldı. Şimdi sıra sende.",
"en_us":"Kneel, little hero. The master of these lands stands before you. My crown was forged in the ashes of a thousand wars. Now it is your turn.",
"ru_ru":"На колени, маленький герой. Перед тобой владыка этих земель. Моя корона выкована из пепла тысячи войн. Теперь твоя очередь."},
"root_mother":{
"az_az":"Şşş... meşə sənin addımlarını çoxdan eşidib. Köklər hər sirrini bilir. Buradan sağ çıxmaq istəyirsənsə, torpağı oyatma.",
"tr_tr":"Şşş... orman adımlarını çoktan duydu. Kökler bütün sırlarını biliyor. Buradan sağ çıkmak istiyorsan toprağı uyandırma.",
"en_us":"Shhh... the forest heard your footsteps long ago. The roots know every secret. If you wish to leave alive, do not wake the earth.",
"ru_ru":"Тише... лес давно услышал твои шаги. Корни знают все твои тайны. Если хочешь уйти живым, не буди землю."},
"frost_tyrant":{
"az_az":"Nə cəsarət... səssizliyimi pozursan. Bu sarayda zaman belə donub. Sənin nəfəsin də indi buz olacaq.",
"tr_tr":"Ne cüret... sessizliğimi bozdun. Bu sarayda zaman bile dondu. Şimdi nefesin de buza dönüşecek.",
"en_us":"How dare you disturb my silence. Even time has frozen in this palace. Soon, your final breath will freeze too.",
"ru_ru":"Как смеешь ты нарушать мою тишину. В этом дворце застыло даже время. Скоро замрёт и твой последний вдох."},
"void_sorcerer":{
"az_az":"Deməli, gəldin. Mənim boşluğuma daxil olmağa cəsarət etdin? Bu dünya sənin üçün çoxdan bitib.",
"tr_tr":"Demek geldin. Hiçliğime girmeye cesaret ettin, öyle mi? Bu dünya senin için çoktan bitti.",
"en_us":"So, you have come. You dare enter my void? Your world ended long before you reached me.",
"ru_ru":"Значит, ты пришёл. Осмелился войти в мою пустоту? Твой мир закончился задолго до нашей встречи."},
"astral_warden":{
"az_az":"Səma qapıları açıldı... Sən ulduzların hökmünə qarşı çıxmağa cəsarət etdin. İndi işığın da, kölgən də mənim hökmümdədir.",
"tr_tr":"Göğün kapıları açıldı... Yıldızların hükmüne karşı gelmeye cüret ettin. Artık ışığın da gölgen de benim hükmüm altında.",
"en_us":"The gates of the heavens are open... You dared defy the will of the stars. Now both your light and your shadow are mine to command.",
"ru_ru":"Небесные врата открыты... Ты осмелился бросить вызов воле звёзд. Теперь и свет, и тень подвластны мне."},
"infernal_lord":{
"az_az":"OOO! Qonaq gəlib! Cəhənnəmin qapısını döymüsən. Gəl görüm, alovumdan qaça biləcəksənmi!",
"tr_tr":"OOO! Misafir gelmiş! Cehennemin kapısını çaldın. Bakalım alevlerimden kaçabilecek misin!",
"en_us":"OHHH! A visitor! You knocked on the gates of the inferno. Let us see if you can outrun my flames!",
"ru_ru":"О-О-О! Гость пожаловал! Ты постучал в врата преисподней. Посмотрим, сумеешь ли ты убежать от моего пламени!"}
}
missing=[boss.upper() for boss in LINES if not os.environ.get("ELEVENLABS_"+boss.upper()+"_VOICE_ID","").strip() and not DEFAULT and not (boss == "astral_warden" and os.environ.get("ELEVENLABS_FALLEN_KING_VOICE_ID","").strip())]
if missing:
    sys.exit("Missing voice ID secrets for: "+", ".join(missing)+". Add each boss-specific ID or set ELEVENLABS_VOICE_ID as a fallback.")

OUT=pathlib.Path("src/main/resources/assets/myinterestingworld/sounds/bosses")
# Frost Tyrant's Daniel voice has already passed this account's API test.
# Reuse it only when another selected voice is blocked by the Free-plan API restriction.
FREE_FALLBACK=os.environ.get("ELEVENLABS_FROST_TYRANT_VOICE_ID","").strip()
for boss,locales in LINES.items():
    voice=os.environ.get("ELEVENLABS_"+boss.upper()+"_VOICE_ID","").strip() or (os.environ.get("ELEVENLABS_FALLEN_KING_VOICE_ID","").strip() if boss == "astral_warden" else DEFAULT)
    using_fallback=False
    for locale,text in locales.items():
        target=OUT/boss/(locale+".ogg")
        target.parent.mkdir(parents=True,exist_ok=True)
        payload=json.dumps({"text":text,"model_id":MODEL,"voice_settings":{"stability":0.38,"similarity_boost":0.82,"style":0.55,"use_speaker_boost":True}}).encode()
        req=urllib.request.Request("https://api.elevenlabs.io/v1/text-to-speech/"+voice+"?output_format=mp3_44100_128",data=payload,headers={"xi-api-key":API_KEY,"Content-Type":"application/json","Accept":"audio/mpeg"},method="POST")
        try:
            with urllib.request.urlopen(req,timeout=120) as response: audio=response.read()
        except urllib.error.HTTPError as e:
            detail=e.read().decode(errors="replace")[:1000]
            paid_voice=("paid_plan_required" in detail or "creator tier or above" in detail or "free_users_not_allowed" in detail)
            if paid_voice and not using_fallback and FREE_FALLBACK and voice != FREE_FALLBACK:
                voice=FREE_FALLBACK
                using_fallback=True
                print("WARNING: "+boss+" voice is blocked on this API plan; using the already-tested Frost Tyrant voice as a temporary fallback.")
                payload=json.dumps({"text":text,"model_id":MODEL,"voice_settings":{"stability":0.38,"similarity_boost":0.82,"style":0.55,"use_speaker_boost":True}}).encode()
                req=urllib.request.Request("https://api.elevenlabs.io/v1/text-to-speech/"+voice+"?output_format=mp3_44100_128",data=payload,headers={"xi-api-key":API_KEY,"Content-Type":"application/json","Accept":"audio/mpeg"},method="POST")
                try:
                    with urllib.request.urlopen(req,timeout=120) as response: audio=response.read()
                except urllib.error.HTTPError as fallback_error:
                    fallback_detail=fallback_error.read().decode(errors="replace")[:1000]
                    sys.exit("The tested Frost Tyrant fallback also failed for "+boss+" ("+locale+"): HTTP "+str(fallback_error.code)+" "+fallback_detail)
            elif paid_voice:
                sys.exit("Voice access blocked for "+boss+" ("+locale+"), and no usable fallback voice is configured.")
            elif "quota_exceeded" in detail or "credits remaining" in detail:
                sys.exit("ElevenLabs voice generation stopped because the account quota is exhausted. The API key is valid; the provider reports: "+detail+". Existing generated voice files are left untouched. No payment or API-key change is required to understand this error.")
            elif e.code == 401:
                sys.exit("ElevenLabs authentication failed (HTTP 401). Safe provider response (no key is printed): "+detail)
            elif e.code == 429:
                sys.exit("ElevenLabs rate/credit limit reached (429). Check plan quota and retry later.")
            else:
                print("ElevenLabs error",boss,locale,e.code,detail)
                raise
        mp3=target.with_suffix(".mp3")
        mp3.write_bytes(audio)
        subprocess.run(["ffmpeg","-y","-loglevel","error","-i",str(mp3),"-c:a","libvorbis","-q:a","5",str(target)],check=True)
        mp3.unlink()
        print("Generated",target)
