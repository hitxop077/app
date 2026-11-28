package net.one97.paytm.moneytransfer.eas_revamp.usecase.payeeinfo;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.paytm.utility.imagelib.VVpVRy;
import java.util.ArrayList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.moneytransfer.base.helper.UhFXwfhx;
import net.one97.paytm.moneytransfer.eas_revamp.components.C7hy1o;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class LNd998w {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements B7.RFQ3AA8 {
        public final /* synthetic */ Function0 aXYSYCVY;
        public final /* synthetic */ LNd998w eLbhX59K;
        public final /* synthetic */ ArrayList eszJ2B0a;
        public final /* synthetic */ Function2 ivfTYNl;
        public final /* synthetic */ String osx7Pl0E;
        public final /* synthetic */ Context zDWsfFRp;

        public AAnYcst(ArrayList arrayList, Function0 function0, LNd998w lNd998w, Context context, Function2 function2, String str) {
            this.eszJ2B0a = arrayList;
            this.aXYSYCVY = function0;
            this.eLbhX59K = lNd998w;
            this.zDWsfFRp = context;
            this.ivfTYNl = function2;
            this.osx7Pl0E = str;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
            if (drawable != null) {
                this.ivfTYNl.invoke(drawable, this.osx7Pl0E);
                return;
            }
            try {
                if (!this.eszJ2B0a.isEmpty()) {
                    this.eszJ2B0a.remove(0);
                }
                if (this.eszJ2B0a.isEmpty()) {
                    this.aXYSYCVY.invoke();
                } else {
                    this.eLbhX59K.eLbhX59K(this.eszJ2B0a, this.zDWsfFRp, this.ivfTYNl, this.aXYSYCVY);
                }
            } catch (Exception unused) {
                this.aXYSYCVY.invoke();
            }
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            try {
                if (!this.eszJ2B0a.isEmpty()) {
                    this.eszJ2B0a.remove(0);
                }
                if (this.eszJ2B0a.isEmpty()) {
                    this.aXYSYCVY.invoke();
                } else {
                    this.eLbhX59K.eLbhX59K(this.eszJ2B0a, this.zDWsfFRp, this.ivfTYNl, this.aXYSYCVY);
                }
            } catch (Exception unused) {
                this.aXYSYCVY.invoke();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements B7.RFQ3AA8 {
        public final /* synthetic */ Function0 aXYSYCVY;
        public final /* synthetic */ LNd998w eLbhX59K;
        public final /* synthetic */ ArrayList eszJ2B0a;
        public final /* synthetic */ Function2 ivfTYNl;
        public final /* synthetic */ String osx7Pl0E;
        public final /* synthetic */ Context zDWsfFRp;

        public MY3jR(ArrayList arrayList, Function0 function0, LNd998w lNd998w, Context context, Function2 function2, String str) {
            this.eszJ2B0a = arrayList;
            this.aXYSYCVY = function0;
            this.eLbhX59K = lNd998w;
            this.zDWsfFRp = context;
            this.ivfTYNl = function2;
            this.osx7Pl0E = str;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
            if (drawable != null) {
                this.ivfTYNl.invoke(drawable, this.osx7Pl0E);
                return;
            }
            try {
                if (!this.eszJ2B0a.isEmpty()) {
                    this.eszJ2B0a.remove(0);
                }
                if (this.eszJ2B0a.isEmpty()) {
                    this.aXYSYCVY.invoke();
                } else {
                    this.eLbhX59K.aXYSYCVY(this.eszJ2B0a, this.zDWsfFRp, this.ivfTYNl, this.aXYSYCVY);
                }
            } catch (Exception unused) {
                this.aXYSYCVY.invoke();
            }
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            try {
                if (!this.eszJ2B0a.isEmpty()) {
                    this.eszJ2B0a.remove(0);
                }
                if (this.eszJ2B0a.isEmpty()) {
                    this.aXYSYCVY.invoke();
                } else {
                    this.eLbhX59K.aXYSYCVY(this.eszJ2B0a, this.zDWsfFRp, this.ivfTYNl, this.aXYSYCVY);
                }
            } catch (Exception unused) {
                this.aXYSYCVY.invoke();
            }
        }
    }

    public final void aXYSYCVY(ArrayList urls, Context context, Function2 onDrawableLoaded, Function0 onAllUrlsFailed) {
        Intrinsics.checkNotNullParameter(urls, "urls");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onDrawableLoaded, "onDrawableLoaded");
        Intrinsics.checkNotNullParameter(onAllUrlsFailed, "onAllUrlsFailed");
        if (urls.isEmpty()) {
            onAllUrlsFailed.invoke();
            return;
        }
        Object obj = urls.get(0);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        String str = (String) obj;
        VVpVRy.MY3jR.C1237MY3jR.oZuW0(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.dhljW.eszJ2B0a(context), str, null, 2, null).oZ7qYn(), "TPAP_MONEYTRANSFER", null, 2, null).gbFHS2(null, new MY3jR(urls, onAllUrlsFailed, this, context, onDrawableLoaded, str));
    }

    public final void eLbhX59K(ArrayList urls, Context context, Function2 onDrawableLoaded, Function0 onAllUrlsFailed) {
        Intrinsics.checkNotNullParameter(urls, "urls");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onDrawableLoaded, "onDrawableLoaded");
        Intrinsics.checkNotNullParameter(onAllUrlsFailed, "onAllUrlsFailed");
        if (urls.isEmpty()) {
            onAllUrlsFailed.invoke();
            return;
        }
        Object obj = urls.get(0);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        String str = (String) obj;
        VVpVRy.MY3jR.C1237MY3jR.oZuW0(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.dhljW.eszJ2B0a(context), str, null, 2, null), "TPAP_MONEYTRANSFER", null, 2, null).gbFHS2(null, new AAnYcst(urls, onAllUrlsFailed, this, context, onDrawableLoaded, str));
    }

    public final Object eszJ2B0a(String str, String str2, String str3, boolean z10, Continuation continuation) {
        ArrayList arrayList = new ArrayList();
        if (str != null) {
            Boxing.boxBoolean(arrayList.add(str));
        }
        if (z10) {
            if (str2 != null) {
                Boxing.boxBoolean(arrayList.add(UhFXwfhx.pOWyalWZ.q1ORKN().jbJcSKo() + str2 + ".png"));
            }
            if (str3 != null) {
                Boxing.boxBoolean(arrayList.add(UhFXwfhx.pOWyalWZ.q1ORKN().x7Pg0Y() + str3 + ".png"));
            }
        }
        arrayList.size();
        return C7hy1o.oyaOvpOs(arrayList);
    }
}
