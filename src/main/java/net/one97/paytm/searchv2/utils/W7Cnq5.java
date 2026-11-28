package net.one97.paytm.searchv2.utils;

import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.eventflux.model.permission.PermissionEvent;
import net.one97.storefront.client.internal.EventFLuxHelper;
import net.one97.storefront.utils.LogUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class W7Cnq5 {
    public final String aXYSYCVY;
    public final List eLbhX59K;
    public final XbU7b eszJ2B0a;
    public IDClkQ0 ivfTYNl;
    public final RFQ3AA8 zDWsfFRp;
    public static final MY3jR osx7Pl0E = new MY3jR(null);
    public static final int dUI84 = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements EventFLuxHelper.EventFluxCallbackListener {

        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class MY3jR {
            public static final /* synthetic */ int[] eszJ2B0a;

            static {
                int[] iArr = new int[PermissionEvent.EventType.values().length];
                try {
                    iArr[PermissionEvent.EventType.GRANTED.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[PermissionEvent.EventType.DENIED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[PermissionEvent.EventType.BLOCKED.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                eszJ2B0a = iArr;
            }
        }

        public AAnYcst() {
        }

        @Override // net.one97.storefront.client.internal.EventFLuxHelper.EventFluxCallbackListener
        public boolean onCollect(com.paytm.eventflux.sdk.MY3jR mY3jR) {
            LogUtils.e(W7Cnq5.this.aXYSYCVY, "beginSubscribe subscriber :: collect " + mY3jR);
            if (!((mY3jR != null ? mY3jR.eszJ2B0a() : null) instanceof PermissionEvent)) {
                return false;
            }
            com.paytm.eventflux.sdk.GU39Hcg gU39HcgEszJ2B0a = mY3jR.eszJ2B0a();
            Intrinsics.checkNotNull(gU39HcgEszJ2B0a, "null cannot be cast to non-null type net.one97.paytm.eventflux.model.permission.PermissionEvent");
            PermissionEvent permissionEvent = (PermissionEvent) gU39HcgEszJ2B0a;
            if (!permissionEvent.getPermissions().contains("android.permission.READ_CONTACTS")) {
                return false;
            }
            int i10 = MY3jR.eszJ2B0a[permissionEvent.getType().ordinal()];
            if (i10 == 1) {
                W7Cnq5.this.eszJ2B0a.leZeY();
                return false;
            }
            if (i10 == 2 || i10 == 3) {
                return false;
            }
            throw new NoWhenBranchMatchedException();
        }

        @Override // net.one97.storefront.client.internal.EventFLuxHelper.EventFluxCallbackListener
        public boolean onFilter(com.paytm.eventflux.sdk.MY3jR mY3jR) {
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements com.paytm.eventflux.sdk.Lx1jI {
        @Override // com.paytm.eventflux.sdk.Lx1jI
        public String getSubscriberName() {
            return "Home";
        }
    }

    public W7Cnq5(XbU7b fluxActionImpl) {
        Intrinsics.checkNotNullParameter(fluxActionImpl, "fluxActionImpl");
        this.eszJ2B0a = fluxActionImpl;
        this.aXYSYCVY = W7Cnq5.class.getSimpleName();
        this.eLbhX59K = CollectionsKt.listOf(EventType.PERMISSIONS_STATE_CHANGE);
        this.zDWsfFRp = new RFQ3AA8();
    }

    public final void eLbhX59K() {
        LogUtils.d(this.aXYSYCVY, "stop Subscribe");
        IDClkQ0 iDClkQ0 = this.ivfTYNl;
        if (iDClkQ0 != null) {
            if (iDClkQ0 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("job");
                iDClkQ0 = null;
            }
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
    }

    public final void zDWsfFRp() {
        LogUtils.d(this.aXYSYCVY, "beginSubscribe");
        this.ivfTYNl = EventFLuxHelper.subscribe(this.zDWsfFRp, this.eLbhX59K, new AAnYcst());
    }
}
