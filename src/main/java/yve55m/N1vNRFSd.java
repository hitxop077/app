package yve55m;

import android.content.ClipData;
import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
import androidx.core.view.B7egvu;
import wodoxfe.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class N1vNRFSd {

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends InputConnectionWrapper {
        public final /* synthetic */ RFQ3AA8 eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(InputConnection inputConnection, boolean z10, RFQ3AA8 rfq3aa8) {
            super(inputConnection, z10);
            this.eszJ2B0a = rfq3aa8;
        }

        @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
        public boolean performPrivateCommand(String str, Bundle bundle) {
            if (N1vNRFSd.ivfTYNl(str, bundle, this.eszJ2B0a)) {
                return true;
            }
            return super.performPrivateCommand(str, bundle);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends InputConnectionWrapper {
        public final /* synthetic */ RFQ3AA8 eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(InputConnection inputConnection, boolean z10, RFQ3AA8 rfq3aa8) {
            super(inputConnection, z10);
            this.eszJ2B0a = rfq3aa8;
        }

        @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
        public boolean commitContent(InputContentInfo inputContentInfo, int i10, Bundle bundle) {
            if (this.eszJ2B0a.eszJ2B0a(XbU7b.osx7Pl0E(inputContentInfo), i10, bundle)) {
                return true;
            }
            return super.commitContent(inputContentInfo, i10, bundle);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        boolean eszJ2B0a(XbU7b xbU7b, int i10, Bundle bundle);
    }

    public static RFQ3AA8 aXYSYCVY(final View view) {
        HicDZW.dUI84(view);
        return new RFQ3AA8() { // from class: yve55m.LNd998w
            @Override // yve55m.N1vNRFSd.RFQ3AA8
            public final boolean eszJ2B0a(XbU7b xbU7b, int i10, Bundle bundle) {
                return N1vNRFSd.eszJ2B0a(view, xbU7b, i10, bundle);
            }
        };
    }

    public static InputConnection eLbhX59K(View view, InputConnection inputConnection, EditorInfo editorInfo) {
        return zDWsfFRp(inputConnection, editorInfo, aXYSYCVY(view));
    }

    public static /* synthetic */ boolean eszJ2B0a(View view, XbU7b xbU7b, int i10, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 25 && (i10 & 1) != 0) {
            try {
                xbU7b.zDWsfFRp();
                Parcelable parcelable = (Parcelable) xbU7b.ivfTYNl();
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", parcelable);
            } catch (Exception unused) {
                return false;
            }
        }
        return B7egvu.baBvqf(view, new androidx.core.view.LNd998w.MY3jR(new ClipData(xbU7b.aXYSYCVY(), new ClipData.Item(xbU7b.eszJ2B0a())), 2).zDWsfFRp(xbU7b.eLbhX59K()).aXYSYCVY(bundle).eszJ2B0a()) == null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    public static boolean ivfTYNl(String str, Bundle bundle, RFQ3AA8 rfq3aa8) throws Throwable {
        boolean z10;
        ResultReceiver resultReceiver;
        ?? EszJ2B0a = 0;
        EszJ2B0a = 0;
        if (bundle == null) {
            return false;
        }
        if (TextUtils.equals("androidx.core.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT", str)) {
            z10 = false;
        } else {
            if (!TextUtils.equals("android.support.v13.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT", str)) {
                return false;
            }
            z10 = true;
        }
        try {
            ResultReceiver resultReceiver2 = (ResultReceiver) bundle.getParcelable(z10 ? "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_RESULT_RECEIVER" : "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_RESULT_RECEIVER");
            try {
                Uri uri = (Uri) bundle.getParcelable(z10 ? "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_URI" : "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_URI");
                ClipDescription clipDescription = (ClipDescription) bundle.getParcelable(z10 ? "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_DESCRIPTION" : "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_DESCRIPTION");
                Uri uri2 = (Uri) bundle.getParcelable(z10 ? "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_LINK_URI" : "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_LINK_URI");
                int i10 = bundle.getInt(z10 ? "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_FLAGS" : "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_FLAGS");
                Bundle bundle2 = (Bundle) bundle.getParcelable(z10 ? "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_OPTS" : "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_OPTS");
                if (uri != null && clipDescription != null) {
                    EszJ2B0a = rfq3aa8.eszJ2B0a(new XbU7b(uri, clipDescription, uri2), i10, bundle2);
                }
                if (resultReceiver2 != 0) {
                    resultReceiver2.send(EszJ2B0a, null);
                }
                return EszJ2B0a;
            } catch (Throwable th2) {
                th = th2;
                resultReceiver = resultReceiver2;
                if (resultReceiver != null) {
                    resultReceiver.send(0, null);
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            resultReceiver = null;
        }
    }

    public static InputConnection zDWsfFRp(InputConnection inputConnection, EditorInfo editorInfo, RFQ3AA8 rfq3aa8) {
        wodoxfe.LNd998w.zDWsfFRp(inputConnection, "inputConnection must be non-null");
        wodoxfe.LNd998w.zDWsfFRp(editorInfo, "editorInfo must be non-null");
        wodoxfe.LNd998w.zDWsfFRp(rfq3aa8, "onCommitContentListener must be non-null");
        if (Build.VERSION.SDK_INT >= 25) {
            return new MY3jR(inputConnection, false, rfq3aa8);
        }
        return yve55m.RFQ3AA8.eszJ2B0a(editorInfo).length == 0 ? inputConnection : new AAnYcst(inputConnection, false, rfq3aa8);
    }
}
