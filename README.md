# Ghar Kharch

Ghar ke roz ke kharche (ration, stationery, bijli, society) ki app: 5 members, har ek ka apna User ID aur password, sabki entries sabko live dikhti hain.

App yahan chalti hai: https://ghar-kharch-217f3.web.app (phone wali APK bhi yahi page kholti hai, isliye update ke liye naya APK nahi chahiye).

> Password is repo mein kahin nahi hain. Repo ko **Private** hi rakhiye.

## Hissa 1: Login chalu karna (sirf ek baar)

Ye kram zaroor rakhein, warna app thodi der band dikhegi.

1. https://console.firebase.google.com kholiye, project **Ghar kharch** chuniye.
2. **Authentication → Get started → Sign-in method → Email/Password** par click karke pehla switch **Enable** kijiye, phir **Save**.
3. Is folder mein **update.bat** par double-click kijiye. Aakhir mein **Deploy complete!** aana chahiye. Isse nayi app aur data ki suraksha ke rules dono lag jaate hain.

## Hissa 2: 5 members ke User ID banana

1. Us phone mein app kholiye jisme Ghar Kharch pehle se chal rahi hai. Login page par **Admin account banayein** dabaiye.
2. Naam, User ID aur password daaliye. **Purana Ghar code** apne aap bhara hoga, use mat hataiye: usi se purani entries dikhti hain.
3. Upar apne naam par click → **Members aur unke password** → **Naya member jodein**. Purane naam list mein dikhenge, unhi ko chuniye taaki purani entries unke naam se judi rahein.
4. Jo User ID aur password dikhe, wo us member ko bhej dijiye. Pehli baar login par wo apna naya password banayega.

| Kaam | Kahan |
|---|---|
| Member password bhool gaya | Members → **Naya password** |
| Kisi ka login band karna | Members → **Band karein** (wapas: **Chalu karein**) |
| Apna password badalna | Naam par click → **Mera password badlein** |

Admin apna password sambhal kar rakhe: app se sirf members ka password naya ban sakta hai, admin ka nahi.

## Hissa 3: GitHub se apne aap update (sirf ek baar)

Command Prompt mein is folder mein jaakar ye chalaiye:

```
firebase init hosting:github
```

- Browser mein GitHub khulega: **Sunil wali ID** se login karke Authorize kijiye.
- *For which GitHub repository…* → `sunilvermav1306-boop/gharkharch-update`
- *Set up the workflow to run a build script…* → **n**
- *Set up automatic deployment… when a PR is merged* → **n**

Isse Firebase ki chaabi GitHub ke Secrets mein apne aap lag jaati hai. Command jo nayi files banaye, unhe GitHub par daalne ki zaroorat nahi: update wali file (`.github/workflows/deploy.yml`) yahan pehle se hai.

## Uske baad app kaise update hogi

`public/index.html` mein badlav karke **main** par Commit kijiye. 1-2 minute mein sabke phone mein nayi app (app dobara kholne par). Progress **Actions** tab mein: hara nishaan = update ho gaya.

`firestore.rules` badle to **update.bat** chalaiye; GitHub sirf app ka page update karta hai.

## Files

| File | Kaam |
|---|---|
| `public/index.html` | Poori app |
| `firestore.rules` | Kaun data dekh aur likh sakta hai |
| `.github/workflows/deploy.yml` | GitHub se auto update |
| `update.bat` | Windows computer se update |
| `version.json` | Purani app ka version number |
| `android/MainActivity.kt` | APK wala code (package `com.example.gharkarcha`) |
