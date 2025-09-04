# Marcel Omni Wallet (Final)

**What you do:** upload everything to a new GitHub repo (branch: `main`) and enable **Pages → GitHub Actions**. Done.

## 1) Before commit (one line)
Edit `github-site/assets/env.js` and set:
```js
DEFAULT_ADDRESS: "0xYOURADDRESSHERE"
```

## 2) Optional secret (tokens list)
In Repo **Settings → Secrets and variables → Actions**, add:
- `COVALYE_API_KEY` (Covalent API key).

## 3) Push to main
Pages workflow deploys the site. Your wallet loads with:
- Multi-chain native balance
- Multi-chain token list (if API key set)
- Password gate (default `marcel123`) locks Full Control (sending + editing).

## Android APK (optional)
If you add signing secrets (`ANDROID_KEYSTORE_BASE64`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`) the **Android** workflow will produce a signed APK artifact.

## Security Notes
- The password gate is client-side; it hides features from casual use. Do **not** paste real private keys.
- Prefer hardware wallet / WalletConnect for real funds (hooks ready to add later).
