# ElevenLabs boss voice setup

The repository contains a GitHub Actions workflow that generates localized OGG dialogue for the four domain bosses. It does not contain an API key or any private credential.

## Required GitHub Actions Secrets
- `ELEVENLABS_API_KEY`: your ElevenLabs API key.
- `ELEVENLABS_VOICE_ID`: fallback voice ID used for all bosses.

Optional per-boss voice overrides:
- `ELEVENLABS_FALLEN_KING_VOICE_ID`
- `ELEVENLABS_ROOT_MOTHER_VOICE_ID`
- `ELEVENLABS_FROST_TYRANT_VOICE_ID`
- `ELEVENLABS_INFERNAL_LORD_VOICE_ID`
- `ELEVENLABS_VOID_SORCERER_VOICE_ID`

Add them in GitHub → repository Settings → Secrets and variables → Actions → New repository secret. Never put keys in source code, chat, commits, or workflow YAML.

## Generate
Open Actions → Generate ElevenLabs boss voices → Run workflow. The workflow creates 16 OGG clips (five bosses × Azerbaijani, Turkish, English and Russian) and commits the generated audio assets to the repository. The workflow intentionally fails early if the required secrets are missing.

The clips are generated assets. The in-game playback hooks and per-player locale selection are a separate integration step; do not assume that generating the files alone makes the boss speak in-game.
