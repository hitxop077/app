package net.one97.paytm.referral.utility;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import com.paytm.utility.imagelib.VVpVRy;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class RFQ3AA8 {
    public static final void aXYSYCVY(ImageView imageView, String str, Context context) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        imageView.setVisibility(0);
        VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.dhljW.eszJ2B0a(context), str, null, 2, null), imageView, null, 2, null);
    }

    public static final Q5YIo eLbhX59K(AppCompatActivity appCompatActivity, Class viewModelClass) {
        Intrinsics.checkNotNullParameter(appCompatActivity, "<this>");
        Intrinsics.checkNotNullParameter(viewModelClass, "viewModelClass");
        Application application = appCompatActivity.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        p691wm.RFQ3AA8 rfq3aa8 = p691wm.RFQ3AA8.eszJ2B0a;
        return new KpPYc30(appCompatActivity, new net.one97.paytm.referral.viewmodel.LNd998w(application, rfq3aa8.ivfTYNl(), rfq3aa8.zDWsfFRp())).eszJ2B0a(viewModelClass);
    }

    public static final String eszJ2B0a(String str) {
        if (str != null) {
            try {
                if (str.length() > 0) {
                    return String.valueOf((long) Float.parseFloat(str));
                }
            } catch (Exception unused) {
            }
        }
        return "0";
    }

    public static final void ivfTYNl(TextView textView, int i10) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setMinLines(i10);
        textView.setMaxLines(i10);
        textView.setEllipsize(TextUtils.TruncateAt.END);
    }

    public static final void osx7Pl0E(TextView textView, String str) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (str != null) {
            if (!(str.length() == 0)) {
                textView.setText(str);
                textView.setVisibility(0);
                return;
            }
        }
        textView.setVisibility(8);
    }

    public static final void zDWsfFRp(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setMinLines(0);
        textView.setMaxLines(IntCompanionObject.MAX_VALUE);
        textView.setEllipsize(null);
    }
}
