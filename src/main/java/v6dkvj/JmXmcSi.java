package v6dkvj;

import android.content.Context;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.moduleinstall.ModuleAvailabilityResponse;
import com.google.android.gms.common.moduleinstall.ModuleInstallResponse;
import com.google.android.gms.common.moduleinstall.internal.ApiFeatureRequest;
import com.google.android.gms.tasks.Task;
import java.util.Arrays;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JmXmcSi extends com.google.android.gms.common.api.LNd998w implements xfksue.RFQ3AA8 {
    public static final com.google.android.gms.common.api.MY3jR.AbstractC0848MY3jR q1ORKN;
    public static final com.google.android.gms.common.api.MY3jR.W7Cnq5 qLLw0g;
    public static final com.google.android.gms.common.api.MY3jR uTIfLNK0;

    static {
        com.google.android.gms.common.api.MY3jR.W7Cnq5 w7Cnq5 = new com.google.android.gms.common.api.MY3jR.W7Cnq5();
        qLLw0g = w7Cnq5;
        VI3TfJlk vI3TfJlk = new VI3TfJlk();
        q1ORKN = vI3TfJlk;
        uTIfLNK0 = new com.google.android.gms.common.api.MY3jR("ModuleInstall.API", vI3TfJlk, w7Cnq5);
    }

    public JmXmcSi(Context context) {
        super(context, uTIfLNK0, com.google.android.gms.common.api.MY3jR.LNd998w.yxejkub, com.google.android.gms.common.api.LNd998w.MY3jR.eLbhX59K);
    }

    public static final ApiFeatureRequest z3luKc(boolean z10, com.google.android.gms.common.api.XbU7b... xbU7bArr) {
        f5zilcb.VVpVRy.uYRSwDm(xbU7bArr, "Requested APIs must not be null.");
        f5zilcb.VVpVRy.aXYSYCVY(xbU7bArr.length > 0, "Please provide at least one OptionalModuleApi.");
        for (com.google.android.gms.common.api.XbU7b xbU7b : xbU7bArr) {
            f5zilcb.VVpVRy.uYRSwDm(xbU7b, "Requested API must not be null.");
        }
        return ApiFeatureRequest.yxejkub(Arrays.asList(xbU7bArr), z10);
    }

    @Override // xfksue.RFQ3AA8
    public final Task eLbhX59K(xfksue.MY3jR mY3jR) {
        return jAM6dcNA(jcwfs78.Bv3FS.eLbhX59K(mY3jR, xfksue.MY3jR.class.getSimpleName()), 27306);
    }

    @Override // xfksue.RFQ3AA8
    public final Task ivfTYNl(com.google.android.gms.common.api.XbU7b... xbU7bArr) {
        final ApiFeatureRequest apiFeatureRequestZ3luKc = z3luKc(false, xbU7bArr);
        if (apiFeatureRequestZ3luKc.q1ORKN().isEmpty()) {
            return a4dh7ol.Lx1jI.osx7Pl0E(new ModuleAvailabilityResponse(true, 0));
        }
        jcwfs78.JmXmcSi.MY3jR mY3jRELbhX59K = jcwfs78.JmXmcSi.eLbhX59K();
        mY3jRELbhX59K.zDWsfFRp(ir9vwy.SFMiYa.eszJ2B0a);
        mY3jRELbhX59K.ivfTYNl(27301);
        mY3jRELbhX59K.eLbhX59K(false);
        mY3jRELbhX59K.aXYSYCVY(new jcwfs78.Gyx10a() { // from class: v6dkvj.SFMiYa
            @Override // jcwfs78.Gyx10a
            public final void accept(Object obj, Object obj2) {
                ((GU39Hcg) ((Jg4Z0Io9) obj).ceTXybVl()).mnnFu(new Gyx10a(this.eszJ2B0a, (a4dh7ol.HicDZW) obj2), apiFeatureRequestZ3luKc);
            }
        });
        return mTWLV(mY3jRELbhX59K.eszJ2B0a());
    }

    @Override // xfksue.RFQ3AA8
    public final Task oZ7qYn(xfksue.LNd998w lNd998w) {
        final ApiFeatureRequest apiFeatureRequestQLLw0g = ApiFeatureRequest.qLLw0g(lNd998w);
        final xfksue.MY3jR mY3jRAXYSYCVY = lNd998w.aXYSYCVY();
        Executor executorELbhX59K = lNd998w.eLbhX59K();
        if (apiFeatureRequestQLLw0g.q1ORKN().isEmpty()) {
            return a4dh7ol.Lx1jI.osx7Pl0E(new ModuleInstallResponse(0));
        }
        if (mY3jRAXYSYCVY == null) {
            jcwfs78.JmXmcSi.MY3jR mY3jRELbhX59K = jcwfs78.JmXmcSi.eLbhX59K();
            mY3jRELbhX59K.zDWsfFRp(ir9vwy.SFMiYa.eszJ2B0a);
            mY3jRELbhX59K.eLbhX59K(true);
            mY3jRELbhX59K.ivfTYNl(27304);
            mY3jRELbhX59K.aXYSYCVY(new jcwfs78.Gyx10a() { // from class: v6dkvj.U080F
                @Override // jcwfs78.Gyx10a
                public final void accept(Object obj, Object obj2) {
                    ((GU39Hcg) ((Jg4Z0Io9) obj).ceTXybVl()).mbqfW(new NUIvmoc(this.eszJ2B0a, (a4dh7ol.HicDZW) obj2), apiFeatureRequestQLLw0g, null);
                }
            });
            return mTWLV(mY3jRELbhX59K.eszJ2B0a());
        }
        f5zilcb.VVpVRy.uTIfLNK0(mY3jRAXYSYCVY);
        jcwfs78.Lx1jI lx1jIETQUrp = executorELbhX59K == null ? eTQUrp(mY3jRAXYSYCVY, xfksue.MY3jR.class.getSimpleName()) : jcwfs78.Bv3FS.aXYSYCVY(mY3jRAXYSYCVY, executorELbhX59K, xfksue.MY3jR.class.getSimpleName());
        final RFQ3AA8 rfq3aa8 = new RFQ3AA8(lx1jIETQUrp);
        final AtomicReference atomicReference = new AtomicReference();
        jcwfs78.Gyx10a gyx10a = new jcwfs78.Gyx10a() { // from class: v6dkvj.Lx1jI
            @Override // jcwfs78.Gyx10a
            public final void accept(Object obj, Object obj2) {
                ((GU39Hcg) ((Jg4Z0Io9) obj).ceTXybVl()).mbqfW(new O5Z56VT6(this.eszJ2B0a, atomicReference, (a4dh7ol.HicDZW) obj2, mY3jRAXYSYCVY), apiFeatureRequestQLLw0g, rfq3aa8);
            }
        };
        jcwfs78.Gyx10a gyx10a2 = new jcwfs78.Gyx10a() { // from class: v6dkvj.Bv3FS
            @Override // jcwfs78.Gyx10a
            public final void accept(Object obj, Object obj2) {
                ((GU39Hcg) ((Jg4Z0Io9) obj).ceTXybVl()).aJzbOa5L(new AXWzg4r(this.eszJ2B0a, (a4dh7ol.HicDZW) obj2), rfq3aa8);
            }
        };
        jcwfs78.VI3TfJlk.MY3jR mY3jREszJ2B0a = jcwfs78.VI3TfJlk.eszJ2B0a();
        mY3jREszJ2B0a.dUI84(lx1jIETQUrp);
        mY3jREszJ2B0a.zDWsfFRp(ir9vwy.SFMiYa.eszJ2B0a);
        mY3jREszJ2B0a.eLbhX59K(true);
        mY3jREszJ2B0a.aXYSYCVY(gyx10a);
        mY3jREszJ2B0a.osx7Pl0E(gyx10a2);
        mY3jREszJ2B0a.ivfTYNl(27305);
        return rJCQt16(mY3jREszJ2B0a.eszJ2B0a()).rtsRj(new a4dh7ol.GU39Hcg() { // from class: v6dkvj.VVpVRy
            @Override // a4dh7ol.GU39Hcg
            public final Task eszJ2B0a(Object obj) {
                com.google.android.gms.common.api.MY3jR.W7Cnq5 w7Cnq5 = JmXmcSi.qLLw0g;
                AtomicReference atomicReference2 = atomicReference;
                return atomicReference2.get() != null ? a4dh7ol.Lx1jI.osx7Pl0E((ModuleInstallResponse) atomicReference2.get()) : a4dh7ol.Lx1jI.ivfTYNl(new ApiException(Status.pz7TsV));
            }
        });
    }
}
