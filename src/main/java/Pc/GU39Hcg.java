package Pc;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.speech.RecognitionListener;
import android.speech.SpeechRecognizer;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class GU39Hcg {
    public Intent aXYSYCVY;
    public final RecognitionListener eLbhX59K;
    public SpeechRecognizer eszJ2B0a;

    public GU39Hcg(Context context, int i10) {
        MY3jR mY3jR = new MY3jR();
        this.eLbhX59K = mY3jR;
        SpeechRecognizer speechRecognizerCreateSpeechRecognizer = SpeechRecognizer.createSpeechRecognizer(context);
        this.eszJ2B0a = speechRecognizerCreateSpeechRecognizer;
        if (speechRecognizerCreateSpeechRecognizer != null) {
            speechRecognizerCreateSpeechRecognizer.setRecognitionListener(mY3jR);
        }
        Intent intent = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        intent.putExtra("android.speech.extra.LANGUAGE_PREFERENCE", "en");
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "free_form");
        intent.putExtra("android.speech.extra.MAX_RESULTS", 3);
        intent.putExtra("android.speech.extra.PARTIAL_RESULTS", true);
        intent.putExtra("android.speech.extras.SPEECH_INPUT_POSSIBLY_COMPLETE_SILENCE_LENGTH_MILLIS", i10);
        this.aXYSYCVY = intent;
    }

    public final void aXYSYCVY() {
        SpeechRecognizer speechRecognizer = this.eszJ2B0a;
        if (speechRecognizer != null) {
            speechRecognizer.destroy();
        }
    }

    public abstract void dUI84(float f10);

    public final String eLbhX59K(int i10) {
        switch (i10) {
            case 1:
                return "Network timeout";
            case 2:
                return "Network error";
            case 3:
                return "Audio recording error";
            case 4:
                return "error from server";
            case 5:
                return "Client side error";
            case 6:
                return "No speech input";
            case 7:
                return "No match";
            case 8:
                return "RecognitionService busy";
            case 9:
                return "Insufficient permissions";
            default:
                return "Didn't understand, please try again.";
        }
    }

    public final void eszJ2B0a() {
        SpeechRecognizer speechRecognizer = this.eszJ2B0a;
        if (speechRecognizer != null) {
            speechRecognizer.cancel();
        }
    }

    public abstract void ivfTYNl(String str);

    public abstract void oZ7qYn();

    public abstract void osx7Pl0E(String str);

    public final void rjljd6i() {
        SpeechRecognizer speechRecognizer = this.eszJ2B0a;
        if (speechRecognizer != null) {
            speechRecognizer.startListening(this.aXYSYCVY);
        }
    }

    public abstract void zDWsfFRp(String str);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements RecognitionListener {
        public MY3jR() {
        }

        @Override // android.speech.RecognitionListener
        public void onBeginningOfSpeech() {
            GU39Hcg.this.oZ7qYn();
        }

        @Override // android.speech.RecognitionListener
        public void onBufferReceived(byte[] bytes) {
            Intrinsics.checkNotNullParameter(bytes, "bytes");
        }

        @Override // android.speech.RecognitionListener
        public void onError(int i10) {
            GU39Hcg.this.zDWsfFRp(GU39Hcg.this.eLbhX59K(i10));
        }

        @Override // android.speech.RecognitionListener
        public void onEvent(int i10, Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
        }

        @Override // android.speech.RecognitionListener
        public void onPartialResults(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            ArrayList<String> stringArrayList = bundle.getStringArrayList("results_recognition");
            if (stringArrayList != null) {
                Iterator<String> it2 = stringArrayList.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                if (it2.hasNext()) {
                    GU39Hcg.this.ivfTYNl(it2.next());
                }
            }
        }

        @Override // android.speech.RecognitionListener
        public void onReadyForSpeech(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
        }

        @Override // android.speech.RecognitionListener
        public void onResults(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            ArrayList<String> stringArrayList = bundle.getStringArrayList("results_recognition");
            if (stringArrayList != null) {
                Iterator<String> it2 = stringArrayList.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                if (it2.hasNext()) {
                    GU39Hcg.this.osx7Pl0E(it2.next());
                }
            }
        }

        @Override // android.speech.RecognitionListener
        public void onRmsChanged(float f10) {
            GU39Hcg.this.dUI84(f10);
        }

        @Override // android.speech.RecognitionListener
        public void onEndOfSpeech() {
        }
    }
}
