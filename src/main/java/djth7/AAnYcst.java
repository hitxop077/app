package djth7;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import besgcl9a.U080F;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import ui8rywy.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();

    /* JADX INFO: renamed from: djth7.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1317AAnYcst implements AdapterView.OnItemClickListener {
        public WeakReference gmzPK;
        public yowbxd6.MY3jR njNibPNp;
        public WeakReference vo5p9AUA;
        public boolean xINpNt2d;
        public AdapterView.OnItemClickListener zYD7SXW6;

        public C1317AAnYcst(yowbxd6.MY3jR mapping, View rootView, AdapterView hostView) {
            Intrinsics.checkNotNullParameter(mapping, "mapping");
            Intrinsics.checkNotNullParameter(rootView, "rootView");
            Intrinsics.checkNotNullParameter(hostView, "hostView");
            this.njNibPNp = mapping;
            this.vo5p9AUA = new WeakReference(hostView);
            this.gmzPK = new WeakReference(rootView);
            this.zYD7SXW6 = hostView.getOnItemClickListener();
            this.xINpNt2d = true;
        }

        public final boolean eszJ2B0a() {
            return this.xINpNt2d;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
            Intrinsics.checkNotNullParameter(view, "view");
            AdapterView.OnItemClickListener onItemClickListener = this.zYD7SXW6;
            if (onItemClickListener != null) {
                onItemClickListener.onItemClick(adapterView, view, i10, j10);
            }
            View view2 = (View) this.gmzPK.get();
            AdapterView adapterView2 = (AdapterView) this.vo5p9AUA.get();
            if (view2 == null || adapterView2 == null) {
                return;
            }
            AAnYcst aAnYcst = AAnYcst.eszJ2B0a;
            AAnYcst.zDWsfFRp(this.njNibPNp, view2, adapterView2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements View.OnClickListener {
        public WeakReference gmzPK;
        public yowbxd6.MY3jR njNibPNp;
        public WeakReference vo5p9AUA;
        public boolean xINpNt2d;
        public View.OnClickListener zYD7SXW6;

        public MY3jR(yowbxd6.MY3jR mapping, View rootView, View hostView) {
            Intrinsics.checkNotNullParameter(mapping, "mapping");
            Intrinsics.checkNotNullParameter(rootView, "rootView");
            Intrinsics.checkNotNullParameter(hostView, "hostView");
            this.njNibPNp = mapping;
            this.vo5p9AUA = new WeakReference(hostView);
            this.gmzPK = new WeakReference(rootView);
            this.zYD7SXW6 = yowbxd6.XbU7b.dUI84(hostView);
            this.xINpNt2d = true;
        }

        public final boolean eszJ2B0a() {
            return this.xINpNt2d;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (btgy23u.MY3jR.zDWsfFRp(this)) {
                return;
            }
            try {
                Intrinsics.checkNotNullParameter(view, "view");
                View.OnClickListener onClickListener = this.zYD7SXW6;
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                }
                View view2 = (View) this.gmzPK.get();
                View view3 = (View) this.vo5p9AUA.get();
                if (view2 == null || view3 == null) {
                    return;
                }
                AAnYcst aAnYcst = AAnYcst.eszJ2B0a;
                AAnYcst.zDWsfFRp(this.njNibPNp, view2, view3);
            } catch (Throwable th2) {
                btgy23u.MY3jR.aXYSYCVY(th2, this);
            }
        }
    }

    public static final MY3jR aXYSYCVY(yowbxd6.MY3jR mapping, View rootView, View hostView) {
        if (btgy23u.MY3jR.zDWsfFRp(AAnYcst.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(mapping, "mapping");
            Intrinsics.checkNotNullParameter(rootView, "rootView");
            Intrinsics.checkNotNullParameter(hostView, "hostView");
            return new MY3jR(mapping, rootView, hostView);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, AAnYcst.class);
            return null;
        }
    }

    public static final C1317AAnYcst eLbhX59K(yowbxd6.MY3jR mapping, View rootView, AdapterView hostView) {
        if (btgy23u.MY3jR.zDWsfFRp(AAnYcst.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(mapping, "mapping");
            Intrinsics.checkNotNullParameter(rootView, "rootView");
            Intrinsics.checkNotNullParameter(hostView, "hostView");
            return new C1317AAnYcst(mapping, rootView, hostView);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, AAnYcst.class);
            return null;
        }
    }

    public static final void ivfTYNl(String eventName, Bundle parameters) {
        if (btgy23u.MY3jR.zDWsfFRp(AAnYcst.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(eventName, "$eventName");
            Intrinsics.checkNotNullParameter(parameters, "$parameters");
            U080F.aXYSYCVY.osx7Pl0E(O5Z56VT6.q1ORKN()).eLbhX59K(eventName, parameters);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, AAnYcst.class);
        }
    }

    public static final void zDWsfFRp(yowbxd6.MY3jR mapping, View rootView, View hostView) {
        if (btgy23u.MY3jR.zDWsfFRp(AAnYcst.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(mapping, "mapping");
            Intrinsics.checkNotNullParameter(rootView, "rootView");
            Intrinsics.checkNotNullParameter(hostView, "hostView");
            final String strAXYSYCVY = mapping.aXYSYCVY();
            final Bundle bundleAXYSYCVY = W7Cnq5.osx7Pl0E.aXYSYCVY(mapping, rootView, hostView);
            eszJ2B0a.osx7Pl0E(bundleAXYSYCVY);
            O5Z56VT6.rtsRj().execute(new Runnable() { // from class: djth7.MY3jR
                @Override // java.lang.Runnable
                public final void run() {
                    AAnYcst.ivfTYNl(strAXYSYCVY, bundleAXYSYCVY);
                }
            });
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, AAnYcst.class);
        }
    }

    public final void osx7Pl0E(Bundle parameters) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(parameters, "parameters");
            String string = parameters.getString("_valueToSum");
            if (string != null) {
                parameters.putDouble("_valueToSum", hby71.W7Cnq5.dUI84(string));
            }
            parameters.putString("_is_fb_codeless", "1");
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }
}
