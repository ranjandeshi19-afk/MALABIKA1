# MALABIKA — Android Native Starter

এটি একটি **প্রাথমিক source scaffold**, সম্পূর্ণ Voice Assistant বা প্রস্তুত APK নয়।

## লক্ষ্য
- Android 14 / Realme 12x 5G-তে প্রথম পরীক্ষা
- `VoiceInteractionService` দিয়ে Default Assistant role অনুরোধ
- Speech recognition-এর প্রাথমিক session
- GitHub Actions দিয়ে Android Studio ছাড়াই Cloud APK build

## APK বানানোর পদ্ধতি
1. ZIP extract করুন।
2. GitHub-এ নতুন repository তৈরি করুন।
3. এই project-এর সব ফাইল repository-তে upload/push করুন।
4. Actions tab খুলে `Build MALABIKA APK` workflow চালান।
5. সফল হলে `MALABIKA-debug-apk` artifact download করুন।

## গুরুত্বপূর্ণ সীমাবদ্ধতা
- এই starter এখনো "Malabika" custom always-on wake-word model অন্তর্ভুক্ত করে না।
- Android `SpeechRecognizer` সাধারণত assistant session খোলার পর কথা শনাক্ত করে; এটি নিজে থেকে "Malabika" wake-word listener নয়।
- Contact lookup, confirmation screen, actual outgoing-call permission flow, incoming-call answering এবং call ending এখনো সম্পূর্ণ করা হয়নি।
- কল কাটা/ধরা নির্ভর করে default dialer বা `InCallService`-এর মতো বিশেষ Android ভূমিকা ও অনুমতির ওপর।
- `ACTION_DIAL` শুধু dialer খোলে; নিজে থেকে কল করে না।
- প্রথমে debug build ও বাস্তব ফোনে পরীক্ষা করুন। Public release-এর আগে privacy notice, permission UX, crash handling, signing এবং policy review দরকার।

## Privacy
এই scaffold কোনো audio server-এ পাঠায় না বা contact list upload করে না। Speech recognition provider/Android configuration অনুযায়ী ডিভাইসের বাইরে প্রসেস হতে পারে; production version-এ offline engine স্পষ্টভাবে যুক্ত ও যাচাই করতে হবে।
