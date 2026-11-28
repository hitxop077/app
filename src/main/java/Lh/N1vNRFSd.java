package Lh;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.Gyx10a;
import net.one97.paytm.passbook.U080F;
import net.one97.paytm.passbook.VI3TfJlk;
import net.one97.paytm.passbook.utility.NUIvmoc;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class N1vNRFSd {
    public final MY3jR aXYSYCVY;
    public Button dUI84;
    public final Ph.MY3jR eLbhX59K;
    public final Activity eszJ2B0a;
    public ImageView ivfTYNl;
    public TextView oZ7qYn;
    public TextView osx7Pl0E;
    public Dialog zDWsfFRp;

    public N1vNRFSd(Activity activity, MY3jR mY3jR, Ph.MY3jR listener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.eszJ2B0a = activity;
        this.aXYSYCVY = mY3jR;
        this.eLbhX59K = listener;
        zPJpxWz();
        zDWsfFRp();
        osx7Pl0E();
    }

    public static final void dUI84(N1vNRFSd n1vNRFSd, View view) {
        n1vNRFSd.eLbhX59K.backClick();
        Dialog dialog = n1vNRFSd.zDWsfFRp;
        if (dialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("customDialog");
            dialog = null;
        }
        dialog.dismiss();
    }

    public static final void oZ7qYn(N1vNRFSd n1vNRFSd, View view) {
        n1vNRFSd.eLbhX59K.backClick();
        Dialog dialog = n1vNRFSd.zDWsfFRp;
        if (dialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("customDialog");
            dialog = null;
        }
        dialog.dismiss();
    }

    public static final void rjljd6i(N1vNRFSd n1vNRFSd, View view) {
        MY3jR mY3jR = n1vNRFSd.aXYSYCVY;
        if (mY3jR != null ? Intrinsics.areEqual(mY3jR.aXYSYCVY(), Boolean.TRUE) : false) {
            n1vNRFSd.eLbhX59K.pressRetry();
        } else {
            n1vNRFSd.eLbhX59K.backClick();
        }
        Dialog dialog = n1vNRFSd.zDWsfFRp;
        if (dialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("customDialog");
            dialog = null;
        }
        dialog.dismiss();
    }

    public final void ivfTYNl(View view) {
        this.ivfTYNl = (ImageView) view.findViewById(U080F.iv_close);
        this.osx7Pl0E = (TextView) view.findViewById(U080F.tv_save_error);
        this.dUI84 = (Button) view.findViewById(U080F.bt_action);
        this.oZ7qYn = (TextView) view.findViewById(U080F.tv_go_back);
    }

    public final void osx7Pl0E() {
        TextView textView = this.oZ7qYn;
        Button button = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvGoBack");
            textView = null;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: Lh.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                N1vNRFSd.dUI84(this.njNibPNp, view);
            }
        });
        ImageView imageView = this.ivfTYNl;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivClose");
            imageView = null;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: Lh.RFQ3AA8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                N1vNRFSd.oZ7qYn(this.njNibPNp, view);
            }
        });
        Button button2 = this.dUI84;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btAction");
        } else {
            button = button2;
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: Lh.LNd998w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                N1vNRFSd.rjljd6i(this.njNibPNp, view);
            }
        });
    }

    public final void zDWsfFRp() {
        String string;
        TextView textView = this.osx7Pl0E;
        Button button = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSaveError");
            textView = null;
        }
        MY3jR mY3jR = this.aXYSYCVY;
        String strEszJ2B0a = mY3jR != null ? mY3jR.eszJ2B0a() : null;
        if (strEszJ2B0a == null || strEszJ2B0a.length() == 0) {
            TextView textView2 = this.osx7Pl0E;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvSaveError");
                textView2 = null;
            }
            string = textView2.getContext().getString(Gyx10a.passbook_tag_text_save_tag_error);
        } else {
            MY3jR mY3jR2 = this.aXYSYCVY;
            string = mY3jR2 != null ? mY3jR2.eszJ2B0a() : null;
        }
        textView.setText(string);
        MY3jR mY3jR3 = this.aXYSYCVY;
        Boolean boolAXYSYCVY = mY3jR3 != null ? mY3jR3.aXYSYCVY() : null;
        if (Intrinsics.areEqual(boolAXYSYCVY, Boolean.TRUE)) {
            TextView textView3 = this.oZ7qYn;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvGoBack");
                textView3 = null;
            }
            NUIvmoc.eImdmIyv(textView3, false, 1, null);
            Button button2 = this.dUI84;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btAction");
                button2 = null;
            }
            Button button3 = this.dUI84;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btAction");
            } else {
                button = button3;
            }
            button2.setText(button.getContext().getText(Gyx10a.passbook_tag_text_try_again));
            return;
        }
        if (Intrinsics.areEqual(boolAXYSYCVY, Boolean.FALSE)) {
            TextView textView4 = this.oZ7qYn;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvGoBack");
                textView4 = null;
            }
            NUIvmoc.jAM6dcNA(textView4);
            Button button4 = this.dUI84;
            if (button4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btAction");
                button4 = null;
            }
            Button button5 = this.dUI84;
            if (button5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btAction");
            } else {
                button = button5;
            }
            button4.setText(button.getContext().getText(Gyx10a.passbook_tag_text_go_back));
            return;
        }
        TextView textView5 = this.oZ7qYn;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvGoBack");
            textView5 = null;
        }
        NUIvmoc.jAM6dcNA(textView5);
        Button button6 = this.dUI84;
        if (button6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btAction");
            button6 = null;
        }
        Button button7 = this.dUI84;
        if (button7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btAction");
        } else {
            button = button7;
        }
        button6.setText(button.getContext().getText(Gyx10a.passbook_tag_text_go_back));
    }

    public final void zPJpxWz() {
        AlertDialog alertDialog = null;
        View viewInflate = this.eszJ2B0a.getLayoutInflater().inflate(VI3TfJlk.dialog_save_tag_error, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate);
        ivfTYNl(viewInflate);
        AlertDialog alertDialogShow = new AlertDialog.Builder(this.eszJ2B0a).setView(viewInflate).setCancelable(false).show();
        this.zDWsfFRp = alertDialogShow;
        if (alertDialogShow == null) {
            Intrinsics.throwUninitializedPropertyAccessException("customDialog");
        } else {
            alertDialog = alertDialogShow;
        }
        Window window = alertDialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
    }
}
