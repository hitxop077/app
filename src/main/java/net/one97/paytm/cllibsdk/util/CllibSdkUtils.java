package net.one97.paytm.cllibsdk.util;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.google.gson.Gson;
import com.paytm.utility.imagelib.VVpVRy;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import net.one97.paytm.cllibsdk.helper.CllibSdkGTMHelper;
import net.one97.paytm.cllibsdk.model.PoweredByBottomLogos;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ)\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J?\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u0014¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u000b8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lnet/one97/paytm/cllibsdk/util/CllibSdkUtils;", "", "<init>", "()V", "Landroid/content/Context;", "context", "LZc/MY3jR;", "logo", "Landroid/graphics/drawable/Drawable;", "getCoreResourceLogo", "(Landroid/content/Context;LZc/MY3jR;)Landroid/graphics/drawable/Drawable;", "", "psp", "Lnet/one97/paytm/cllibsdk/model/PoweredByBottomLogos;", "logoType", "", "isUltraModeEnabled", "getLogoUrlForPSPAndLogoType", "(Ljava/lang/String;Lnet/one97/paytm/cllibsdk/model/PoweredByBottomLogos;Z)Ljava/lang/String;", "pspName", "LB7/RFQ3AA8;", "callback", "", "getCommonPoweredByLogo", "(Landroid/content/Context;Ljava/lang/String;Lnet/one97/paytm/cllibsdk/model/PoweredByBottomLogos;ZLB7/RFQ3AA8;)V", RkpDetection.RKP_TAG, "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "cl-lib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CllibSdkUtils {
    public static final CllibSdkUtils INSTANCE = new CllibSdkUtils();
    private static final String TAG = "CLLIBSDK";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements B7.RFQ3AA8 {
        public final /* synthetic */ boolean aXYSYCVY;
        public final /* synthetic */ Context eLbhX59K;
        public final /* synthetic */ Ref.ObjectRef eszJ2B0a;
        public final /* synthetic */ B7.RFQ3AA8 zDWsfFRp;

        public AAnYcst(Ref.ObjectRef objectRef, boolean z10, Context context, B7.RFQ3AA8 rfq3aa8) {
            this.eszJ2B0a = objectRef;
            this.aXYSYCVY = z10;
            this.eLbhX59K = context;
            this.zDWsfFRp = rfq3aa8;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
            this.eszJ2B0a.element = drawable;
            CllibSdkUtils.INSTANCE.getTAG();
            Objects.toString(drawable);
            this.zDWsfFRp.onSuccess(drawable, lNd998w);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            CllibSdkUtils.INSTANCE.getTAG();
            if (exc != null) {
                exc.getLocalizedMessage();
            }
            this.eszJ2B0a.element = this.aXYSYCVY ? fc6oya3h.RFQ3AA8.osx7Pl0E(this.eLbhX59K, p501qc.MY3jR.ultra_powered_by_upi_rupay) : fc6oya3h.RFQ3AA8.osx7Pl0E(this.eLbhX59K, p501qc.MY3jR.powered_by_upi_rupay);
            this.zDWsfFRp.onSuccess(this.eszJ2B0a.element, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements B7.RFQ3AA8 {
        public final /* synthetic */ boolean aXYSYCVY;
        public final /* synthetic */ Context eLbhX59K;
        public final /* synthetic */ Ref.ObjectRef eszJ2B0a;
        public final /* synthetic */ B7.RFQ3AA8 zDWsfFRp;

        public LNd998w(Ref.ObjectRef objectRef, boolean z10, Context context, B7.RFQ3AA8 rfq3aa8) {
            this.eszJ2B0a = objectRef;
            this.aXYSYCVY = z10;
            this.eLbhX59K = context;
            this.zDWsfFRp = rfq3aa8;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
            this.eszJ2B0a.element = drawable;
            CllibSdkUtils.INSTANCE.getTAG();
            Objects.toString(this.eszJ2B0a.element);
            this.zDWsfFRp.onSuccess(drawable, lNd998w);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            CllibSdkUtils.INSTANCE.getTAG();
            if (exc != null) {
                exc.getLocalizedMessage();
            }
            this.eszJ2B0a.element = this.aXYSYCVY ? fc6oya3h.RFQ3AA8.osx7Pl0E(this.eLbhX59K, p501qc.MY3jR.ultra_powered_by_upi_autopay) : fc6oya3h.RFQ3AA8.osx7Pl0E(this.eLbhX59K, p501qc.MY3jR.powered_by_upi_autopay);
            this.zDWsfFRp.onSuccess(this.eszJ2B0a.element, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[PoweredByBottomLogos.values().length];
            try {
                iArr[PoweredByBottomLogos.UPI_RUPAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PoweredByBottomLogos.UPI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PoweredByBottomLogos.UPI_AUTOPAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements B7.RFQ3AA8 {
        public final /* synthetic */ boolean aXYSYCVY;
        public final /* synthetic */ Context eLbhX59K;
        public final /* synthetic */ Ref.ObjectRef eszJ2B0a;
        public final /* synthetic */ B7.RFQ3AA8 zDWsfFRp;

        public RFQ3AA8(Ref.ObjectRef objectRef, boolean z10, Context context, B7.RFQ3AA8 rfq3aa8) {
            this.eszJ2B0a = objectRef;
            this.aXYSYCVY = z10;
            this.eLbhX59K = context;
            this.zDWsfFRp = rfq3aa8;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
            this.eszJ2B0a.element = drawable;
            CllibSdkUtils.INSTANCE.getTAG();
            Objects.toString(this.eszJ2B0a.element);
            this.zDWsfFRp.onSuccess(drawable, lNd998w);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            CllibSdkUtils.INSTANCE.getTAG();
            if (exc != null) {
                exc.getLocalizedMessage();
            }
            this.eszJ2B0a.element = this.aXYSYCVY ? fc6oya3h.RFQ3AA8.osx7Pl0E(this.eLbhX59K, p501qc.MY3jR.ultra_powered_by_upi) : fc6oya3h.RFQ3AA8.osx7Pl0E(this.eLbhX59K, p501qc.MY3jR.powered_by_upi);
            this.zDWsfFRp.onSuccess(this.eszJ2B0a.element, null);
        }
    }

    private CllibSdkUtils() {
    }

    public static /* synthetic */ void getCommonPoweredByLogo$default(CllibSdkUtils cllibSdkUtils, Context context, String str, PoweredByBottomLogos poweredByBottomLogos, boolean z10, B7.RFQ3AA8 rfq3aa8, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        cllibSdkUtils.getCommonPoweredByLogo(context, str, poweredByBottomLogos, z10, rfq3aa8);
    }

    private final Drawable getCoreResourceLogo(Context context, Zc.MY3jR logo) throws wndzh.MY3jR {
        try {
            return fc6oya3h.RFQ3AA8.osx7Pl0E(context, Yc.MY3jR.eszJ2B0a.eszJ2B0a(logo));
        } catch (wndzh.MY3jR e10) {
            e10.getMessage();
            throw e10;
        } catch (Exception e11) {
            new wndzh.AAnYcst("Failed to get core resource logo: " + Reflection.getOrCreateKotlinClass(e11.getClass()).getSimpleName() + ": " + e11.getMessage(), e11).getMessage();
            return null;
        }
    }

    private final String getLogoUrlForPSPAndLogoType(String psp, PoweredByBottomLogos logoType, boolean isUltraModeEnabled) {
        HashMap map;
        String poweredByPSPLogoUrlsList = CllibSdkGTMHelper.INSTANCE.getPoweredByPSPLogoUrlsList(logoType, isUltraModeEnabled);
        if (poweredByPSPLogoUrlsList == null || (map = (HashMap) new Gson().fromJson(poweredByPSPLogoUrlsList, (Type) HashMap.class)) == null) {
            return null;
        }
        map.toString();
        return (String) map.get(psp);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void getCommonPoweredByLogo(Context context, String pspName, PoweredByBottomLogos logo, boolean isUltraModeEnabled, B7.RFQ3AA8 callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(logo, "logo");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String logoUrlForPSPAndLogoType = pspName != null ? INSTANCE.getLogoUrlForPSPAndLogoType(pspName, logo, isUltraModeEnabled) : null;
        int i10 = MY3jR.eszJ2B0a[logo.ordinal()];
        if (i10 == 1) {
            if (logoUrlForPSPAndLogoType != null && !StringsKt.isBlank(logoUrlForPSPAndLogoType)) {
                VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.dhljW.eszJ2B0a(context), logoUrlForPSPAndLogoType, null, 2, null).ivfTYNl(B7.AAnYcst.ALL).gbFHS2(null, new AAnYcst(objectRef, isUltraModeEnabled, context, callback));
                return;
            }
            T tOsx7Pl0E = isUltraModeEnabled ? fc6oya3h.RFQ3AA8.osx7Pl0E(context, p501qc.MY3jR.ultra_powered_by_upi_rupay) : fc6oya3h.RFQ3AA8.osx7Pl0E(context, p501qc.MY3jR.powered_by_upi_rupay);
            objectRef.element = tOsx7Pl0E;
            callback.onSuccess(tOsx7Pl0E, null);
            return;
        }
        if (i10 == 2) {
            if (logoUrlForPSPAndLogoType != null && !StringsKt.isBlank(logoUrlForPSPAndLogoType)) {
                VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.dhljW.eszJ2B0a(context), logoUrlForPSPAndLogoType, null, 2, null).gbFHS2(null, new RFQ3AA8(objectRef, isUltraModeEnabled, context, callback));
                return;
            }
            Objects.toString(objectRef.element);
            T tOsx7Pl0E2 = isUltraModeEnabled ? fc6oya3h.RFQ3AA8.osx7Pl0E(context, p501qc.MY3jR.ultra_powered_by_upi) : fc6oya3h.RFQ3AA8.osx7Pl0E(context, p501qc.MY3jR.powered_by_upi);
            objectRef.element = tOsx7Pl0E2;
            callback.onSuccess(tOsx7Pl0E2, null);
            return;
        }
        if (i10 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        if (logoUrlForPSPAndLogoType != null && !StringsKt.isBlank(logoUrlForPSPAndLogoType)) {
            VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.dhljW.eszJ2B0a(context), logoUrlForPSPAndLogoType, null, 2, null).ivfTYNl(B7.AAnYcst.ALL).gbFHS2(null, new LNd998w(objectRef, isUltraModeEnabled, context, callback));
            return;
        }
        T tOsx7Pl0E3 = isUltraModeEnabled ? fc6oya3h.RFQ3AA8.osx7Pl0E(context, p501qc.MY3jR.ultra_powered_by_upi_autopay) : fc6oya3h.RFQ3AA8.osx7Pl0E(context, p501qc.MY3jR.powered_by_upi_autopay);
        objectRef.element = tOsx7Pl0E3;
        callback.onSuccess(tOsx7Pl0E3, null);
    }

    public final String getTAG() {
        return TAG;
    }
}
