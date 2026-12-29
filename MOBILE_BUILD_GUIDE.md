# Build the demo APK using only your Samsung phone

This project is an offline visual demo with simulated targets. It does not connect to Free Fire or reveal real opponents.

## Build in the cloud from your phone

1. Download and extract this ZIP using **My Files** on your Samsung phone.
2. In your browser, sign in to GitHub and create a new **public** repository named `FreeFireEspDemo`. (Do not upload passwords, keys, or private information.)
3. Open the repository, choose **Add file → Upload files**, and upload the extracted project files and folders, including the hidden `.github/workflows/android-apk.yml` workflow. If the mobile site hides the workflow folder, use GitHub's desktop-site option or the GitHub app/browser file picker.
4. Commit the files to the `main` branch.
5. Open the repository's **Actions** tab. Select **Build Android demo APK** and tap **Run workflow** if it has not started automatically.
6. Open the completed workflow run, scroll to **Artifacts**, and download `FreeFireEspDemo-apk`.
7. Extract the downloaded artifact ZIP in My Files. Tap `app-debug.apk` and follow Android's installation prompt. Samsung may ask you to allow installation from that browser or My Files; only allow it for the file you intentionally built.

## If Actions is unavailable
The repository must have GitHub Actions enabled. Check the Actions tab and enable workflows for the repository.

## Build output
`app/build/outputs/apk/debug/app-debug.apk`
