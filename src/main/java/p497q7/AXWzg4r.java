package p497q7;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Looper;
import android.view.View;
import android.view.WindowManager;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AXWzg4r {
    public static VVpVRy aXYSYCVY;
    public static boolean eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    public class AAnYcst implements View.OnClickListener {
        public final /* synthetic */ JmXmcSi njNibPNp;
        public final /* synthetic */ SFMiYa vo5p9AUA;

        public AAnYcst(JmXmcSi jmXmcSi, SFMiYa sFMiYa) {
            this.njNibPNp = jmXmcSi;
            this.vo5p9AUA = sFMiYa;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.njNibPNp.cancel();
            AXWzg4r.eszJ2B0a = false;
            SFMiYa sFMiYa = this.vo5p9AUA;
            if (sFMiYa != null) {
                sFMiYa.onDialogNegativeClick();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    public class Bv3FS implements View.OnClickListener {
        public final /* synthetic */ JmXmcSi njNibPNp;

        public Bv3FS(JmXmcSi jmXmcSi) {
            this.njNibPNp = jmXmcSi;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.njNibPNp.cancel();
            AXWzg4r.eszJ2B0a = false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    public class GU39Hcg implements View.OnClickListener {
        public final /* synthetic */ JmXmcSi njNibPNp;
        public final /* synthetic */ U080F vo5p9AUA;

        public GU39Hcg(JmXmcSi jmXmcSi, U080F u080f) {
            this.njNibPNp = jmXmcSi;
            this.vo5p9AUA = u080f;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.njNibPNp.cancel();
            AXWzg4r.eszJ2B0a = false;
            U080F u080f = this.vo5p9AUA;
            if (u080f != null) {
                u080f.onDialogDismissed();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    public class HicDZW implements View.OnClickListener {
        public final /* synthetic */ JmXmcSi njNibPNp;

        public HicDZW(JmXmcSi jmXmcSi) {
            this.njNibPNp = jmXmcSi;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (AXWzg4r.aXYSYCVY != null) {
                AXWzg4r.aXYSYCVY.onOkClick();
                AXWzg4r.aXYSYCVY = null;
            }
            this.njNibPNp.cancel();
            AXWzg4r.eszJ2B0a = false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    public class JQAVH implements View.OnClickListener {
        public final /* synthetic */ JmXmcSi njNibPNp;

        public JQAVH(JmXmcSi jmXmcSi) {
            this.njNibPNp = jmXmcSi;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (AXWzg4r.aXYSYCVY != null) {
                AXWzg4r.aXYSYCVY.onOkClick();
                AXWzg4r.aXYSYCVY = null;
            }
            this.njNibPNp.cancel();
            AXWzg4r.eszJ2B0a = false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    public class LNd998w implements View.OnClickListener {
        public final /* synthetic */ JmXmcSi njNibPNp;
        public final /* synthetic */ SFMiYa vo5p9AUA;

        public LNd998w(JmXmcSi jmXmcSi, SFMiYa sFMiYa) {
            this.njNibPNp = jmXmcSi;
            this.vo5p9AUA = sFMiYa;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.njNibPNp.cancel();
            AXWzg4r.eszJ2B0a = false;
            SFMiYa sFMiYa = this.vo5p9AUA;
            if (sFMiYa != null) {
                sFMiYa.onDialogNegativeClick();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    public class Lx1jI implements View.OnClickListener {
        public final /* synthetic */ JmXmcSi njNibPNp;
        public final /* synthetic */ U080F vo5p9AUA;

        public Lx1jI(JmXmcSi jmXmcSi, U080F u080f) {
            this.njNibPNp = jmXmcSi;
            this.vo5p9AUA = u080f;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.njNibPNp.cancel();
            AXWzg4r.eszJ2B0a = false;
            U080F u080f = this.vo5p9AUA;
            if (u080f != null) {
                u080f.onDialogDismissed();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    public class MY3jR implements View.OnClickListener {
        public final /* synthetic */ JmXmcSi njNibPNp;
        public final /* synthetic */ SFMiYa vo5p9AUA;

        public MY3jR(JmXmcSi jmXmcSi, SFMiYa sFMiYa) {
            this.njNibPNp = jmXmcSi;
            this.vo5p9AUA = sFMiYa;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.njNibPNp.cancel();
            AXWzg4r.eszJ2B0a = false;
            SFMiYa sFMiYa = this.vo5p9AUA;
            if (sFMiYa != null) {
                sFMiYa.onDialogPositiveClick();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    public class N1vNRFSd implements DialogInterface.OnClickListener {
        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            dialogInterface.cancel();
            AXWzg4r.eszJ2B0a = false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    public class RFQ3AA8 implements View.OnClickListener {
        public final /* synthetic */ JmXmcSi njNibPNp;
        public final /* synthetic */ SFMiYa vo5p9AUA;

        public RFQ3AA8(JmXmcSi jmXmcSi, SFMiYa sFMiYa) {
            this.njNibPNp = jmXmcSi;
            this.vo5p9AUA = sFMiYa;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.njNibPNp.cancel();
            AXWzg4r.eszJ2B0a = false;
            SFMiYa sFMiYa = this.vo5p9AUA;
            if (sFMiYa != null) {
                sFMiYa.onDialogPositiveClick();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    public interface SFMiYa {
        void onDialogNegativeClick();

        void onDialogPositiveClick();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface U080F {
        void onDialogDismissed();
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    public interface VVpVRy {
        void onOkClick();
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    public class W7Cnq5 implements View.OnClickListener {
        public final /* synthetic */ JmXmcSi njNibPNp;

        public W7Cnq5(JmXmcSi jmXmcSi) {
            this.njNibPNp = jmXmcSi;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.njNibPNp.cancel();
            AXWzg4r.eszJ2B0a = false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    public class XbU7b implements View.OnClickListener {
        public final /* synthetic */ JmXmcSi njNibPNp;
        public final /* synthetic */ U080F vo5p9AUA;

        public XbU7b(JmXmcSi jmXmcSi, U080F u080f) {
            this.njNibPNp = jmXmcSi;
            this.vo5p9AUA = u080f;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.njNibPNp.cancel();
            AXWzg4r.eszJ2B0a = false;
            U080F u080f = this.vo5p9AUA;
            if (u080f != null) {
                u080f.onDialogDismissed();
            }
        }
    }

    public static /* synthetic */ void aXYSYCVY(VI3TfJlk vI3TfJlk, U080F u080f, View view) {
        vI3TfJlk.cancel();
        if (u080f != null) {
            u080f.onDialogDismissed();
        }
    }

    public static void dUI84() {
        eszJ2B0a = false;
    }

    public static void jAM6dcNA(Context context, String str, String str2, U080F u080f) {
        if (eszJ2B0a || context == null || !(context instanceof Activity) || ((Activity) context).isFinishing()) {
            return;
        }
        JmXmcSi jmXmcSi = new JmXmcSi(context);
        if (str != null) {
            jmXmcSi.setTitle(str);
        }
        if (str2 != null) {
            jmXmcSi.zDWsfFRp(str2);
        }
        jmXmcSi.setCancelable(false);
        WindowManager.LayoutParams layoutParamsOZ7qYn = oZ7qYn(jmXmcSi);
        jmXmcSi.eLbhX59K(-1, context.getString(Db8eU7XV.ok_text), new Lx1jI(jmXmcSi, u080f));
        jmXmcSi.eLbhX59K(-2, context.getString(Db8eU7XV.cancel), new Bv3FS(jmXmcSi));
        jmXmcSi.show();
        if (layoutParamsOZ7qYn != null) {
            jmXmcSi.getWindow().setAttributes(layoutParamsOZ7qYn);
        }
        eszJ2B0a = true;
    }

    public static void mTWLV(Context context, String str, String str2, SFMiYa sFMiYa) {
        if (eszJ2B0a || context == null || !(context instanceof Activity) || ((Activity) context).isFinishing()) {
            return;
        }
        JmXmcSi jmXmcSi = new JmXmcSi(context);
        if (str != null) {
            jmXmcSi.setTitle(str);
        }
        if (str2 != null) {
            jmXmcSi.zDWsfFRp(str2);
        }
        jmXmcSi.setCancelable(false);
        WindowManager.LayoutParams layoutParamsOZ7qYn = oZ7qYn(jmXmcSi);
        jmXmcSi.eLbhX59K(-1, context.getString(Db8eU7XV.ok_text), new MY3jR(jmXmcSi, sFMiYa));
        jmXmcSi.eLbhX59K(-2, context.getString(Db8eU7XV.cancel), new AAnYcst(jmXmcSi, sFMiYa));
        jmXmcSi.show();
        if (layoutParamsOZ7qYn != null) {
            jmXmcSi.getWindow().setAttributes(layoutParamsOZ7qYn);
        }
        eszJ2B0a = true;
    }

    public static WindowManager.LayoutParams oZ7qYn(Dialog dialog) {
        WindowManager.LayoutParams layoutParams = null;
        try {
            WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams();
            try {
                layoutParams2.copyFrom(dialog.getWindow().getAttributes());
                layoutParams2.width = -1;
                layoutParams2.height = -2;
                return layoutParams2;
            } catch (Exception e10) {
                e = e10;
                layoutParams = layoutParams2;
                e.getMessage();
                return layoutParams;
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    public static void oyaOvpOs(Context context, String str, String str2, U080F u080f) {
        if (eszJ2B0a || context == null || !(context instanceof Activity) || ((Activity) context).isFinishing()) {
            return;
        }
        JmXmcSi jmXmcSi = new JmXmcSi(context);
        if (str != null) {
            jmXmcSi.setTitle(str);
        }
        if (str2 != null) {
            jmXmcSi.zDWsfFRp(str2);
        }
        jmXmcSi.setCancelable(false);
        WindowManager.LayoutParams layoutParamsOZ7qYn = oZ7qYn(jmXmcSi);
        jmXmcSi.eLbhX59K(-1, context.getString(Db8eU7XV.string_report_error), new XbU7b(jmXmcSi, u080f));
        jmXmcSi.eLbhX59K(-2, context.getString(Db8eU7XV.cancel), new W7Cnq5(jmXmcSi));
        jmXmcSi.show();
        if (layoutParamsOZ7qYn != null) {
            jmXmcSi.getWindow().setAttributes(layoutParamsOZ7qYn);
        }
        eszJ2B0a = true;
    }

    public static void q1ORKN(Context context, String str, String str2, boolean z10, boolean z11) {
        if (context == null || str2 == null || Looper.myLooper() != Looper.getMainLooper()) {
            Objects.toString(Thread.currentThread());
            Ac.HicDZW.eLbhX59K("CustomDialog Thread : " + Thread.currentThread() + " : " + str2);
            Ac.HicDZW.zDWsfFRp(new Exception());
            return;
        }
        boolean z12 = context instanceof Activity;
        if (z12 && !eszJ2B0a && z12) {
            Activity activity = (Activity) context;
            if (activity.isFinishing() || activity.isDestroyed()) {
                return;
            }
            JmXmcSi jmXmcSi = new JmXmcSi(context);
            jmXmcSi.osx7Pl0E(z11);
            jmXmcSi.setTitle(str);
            jmXmcSi.zDWsfFRp(str2);
            jmXmcSi.setCancelable(z10);
            WindowManager.LayoutParams layoutParamsOZ7qYn = oZ7qYn(jmXmcSi);
            jmXmcSi.eLbhX59K(-3, context.getString(Db8eU7XV.f4147ok), new HicDZW(jmXmcSi));
            if (!z12 || activity.isFinishing() || activity.isDestroyed()) {
                return;
            }
            jmXmcSi.show();
            if (layoutParamsOZ7qYn != null && jmXmcSi.getWindow() != null) {
                jmXmcSi.getWindow().setAttributes(layoutParamsOZ7qYn);
            }
            eszJ2B0a = true;
            jmXmcSi.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: q7.NUIvmoc
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    AXWzg4r.eszJ2B0a = false;
                }
            });
        }
    }

    public static void qLLw0g(Context context, String str, String str2, boolean z10) {
        q1ORKN(context, str, str2, z10, false);
    }

    public static void rJCQt16(Context context, String str, String str2) {
        if (eszJ2B0a || ((Activity) context).isFinishing()) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(str).setMessage(str2).setCancelable(false);
        builder.setPositiveButton(R.string.ok, new N1vNRFSd());
        builder.show();
        eszJ2B0a = true;
    }

    public static void rjljd6i(VVpVRy vVpVRy) {
        aXYSYCVY = vVpVRy;
    }

    public static void rtsRj(Context context, String str, String str2, U080F u080f) {
        if (eszJ2B0a || context == null || !(context instanceof Activity) || ((Activity) context).isFinishing()) {
            return;
        }
        JmXmcSi jmXmcSi = new JmXmcSi(context);
        if (str != null) {
            jmXmcSi.setTitle(str);
        }
        if (str2 != null) {
            jmXmcSi.zDWsfFRp(str2);
        }
        jmXmcSi.setCancelable(false);
        WindowManager.LayoutParams layoutParamsOZ7qYn = oZ7qYn(jmXmcSi);
        jmXmcSi.eLbhX59K(-3, context.getString(Db8eU7XV.f4147ok), new GU39Hcg(jmXmcSi, u080f));
        jmXmcSi.show();
        if (layoutParamsOZ7qYn != null) {
            jmXmcSi.getWindow().setAttributes(layoutParamsOZ7qYn);
        }
        eszJ2B0a = true;
    }

    public static void uTIfLNK0(Context context, String str, boolean z10, boolean z11) {
        if (!(context instanceof Activity) || eszJ2B0a || context == null || ((Activity) context).isFinishing()) {
            return;
        }
        JmXmcSi jmXmcSi = new JmXmcSi(context);
        jmXmcSi.osx7Pl0E(z11);
        jmXmcSi.zDWsfFRp(str);
        jmXmcSi.setCancelable(z10);
        jmXmcSi.eszJ2B0a();
        WindowManager.LayoutParams layoutParamsOZ7qYn = oZ7qYn(jmXmcSi);
        jmXmcSi.eLbhX59K(-3, context.getString(Db8eU7XV.f4147ok), new JQAVH(jmXmcSi));
        jmXmcSi.show();
        if (layoutParamsOZ7qYn != null && jmXmcSi.getWindow() != null) {
            jmXmcSi.getWindow().setAttributes(layoutParamsOZ7qYn);
        }
        eszJ2B0a = true;
        jmXmcSi.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: q7.Gyx10a
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                AXWzg4r.eszJ2B0a = false;
            }
        });
    }

    public static void uYRSwDm(Context context, String str, String str2, String str3, final U080F u080f) {
        if (context == null || !(context instanceof Activity) || ((Activity) context).isFinishing()) {
            return;
        }
        final VI3TfJlk vI3TfJlk = new VI3TfJlk(context);
        vI3TfJlk.setCancelable(false);
        vI3TfJlk.osx7Pl0E(str, str2, str3, new View.OnClickListener() { // from class: q7.O5Z56VT6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AXWzg4r.aXYSYCVY(vI3TfJlk, u080f, view);
            }
        });
        vI3TfJlk.show();
        WindowManager.LayoutParams layoutParamsOZ7qYn = oZ7qYn(vI3TfJlk);
        if (layoutParamsOZ7qYn != null) {
            vI3TfJlk.getWindow().setAttributes(layoutParamsOZ7qYn);
        }
    }

    public static void yxejkub(Context context, String str, String str2, SFMiYa sFMiYa) {
        if (eszJ2B0a || context == null || !(context instanceof Activity) || ((Activity) context).isFinishing()) {
            return;
        }
        JmXmcSi jmXmcSi = new JmXmcSi(context);
        if (str != null) {
            jmXmcSi.setTitle(str);
        }
        if (str2 != null) {
            jmXmcSi.zDWsfFRp(str2);
        }
        jmXmcSi.setCancelable(false);
        WindowManager.LayoutParams layoutParamsOZ7qYn = oZ7qYn(jmXmcSi);
        jmXmcSi.eLbhX59K(-1, context.getString(Db8eU7XV.download), new RFQ3AA8(jmXmcSi, sFMiYa));
        jmXmcSi.eLbhX59K(-2, context.getString(Db8eU7XV.skip), new LNd998w(jmXmcSi, sFMiYa));
        jmXmcSi.show();
        if (layoutParamsOZ7qYn != null) {
            jmXmcSi.getWindow().setAttributes(layoutParamsOZ7qYn);
        }
        eszJ2B0a = true;
    }

    public static void zPJpxWz(Context context, String str, String str2) {
        qLLw0g(context, str, str2, false);
    }
}
