package net.one97.paytm.homepage.viewmodel;

import android.app.Application;
import android.content.Context;
import android.graphics.Point;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.CuakH3s9;
import androidx.lifecycle.ZKBAd;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QChIE25g;
import kotlinx.coroutines.QLaNltKD;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.view.viewmodel.SingleEventLiveData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010%\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0007\u0018\u0000 u2\u00020\u0001:\u0001vB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\nJ\u0013\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b¢\u0006\u0004\b\u000f\u0010\rJ\u0015\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fR)\u0010$\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060 0\u000b8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\rR\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b8\u0006¢\u0006\f\n\u0004\b%\u0010\"\u001a\u0004\b&\u0010\rR\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b8\u0006¢\u0006\f\n\u0004\b(\u0010\"\u001a\u0004\b)\u0010\rR\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b8\u0006¢\u0006\f\n\u0004\b+\u0010\"\u001a\u0004\b,\u0010\rR\u001d\u00103\u001a\b\u0012\u0004\u0012\u00020\u00100.8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001d\u00106\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b8\u0006¢\u0006\f\n\u0004\b4\u0010\"\u001a\u0004\b5\u0010\rR\u001c\u00108\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010\"R\u001c\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010\"R\u001d\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b8\u0006¢\u0006\f\n\u0004\b;\u0010\"\u001a\u0004\b<\u0010\rR\"\u0010C\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010\nR\u001f\u0010G\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010D0\u000b8\u0006¢\u0006\f\n\u0004\bE\u0010\"\u001a\u0004\bF\u0010\rR(\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010\"\u001a\u0004\bI\u0010\r\"\u0004\bJ\u0010KR#\u0010R\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020D0M8\u0006¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR\u001d\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00180\u000b8\u0006¢\u0006\f\n\u0004\bS\u0010\"\u001a\u0004\bT\u0010\rR\u001d\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b8\u0006¢\u0006\f\n\u0004\bV\u0010\"\u001a\u0004\bW\u0010\rR\u001d\u0010[\u001a\b\u0012\u0004\u0012\u00020\u00060.8\u0006¢\u0006\f\n\u0004\bY\u00100\u001a\u0004\bZ\u00102R\u001d\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00180\u000b8\u0006¢\u0006\f\n\u0004\b\\\u0010\"\u001a\u0004\b]\u0010\rR\u001d\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00060_8\u0006¢\u0006\f\n\u0004\b`\u0010a\u001a\u0004\bb\u0010cR\"\u0010h\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\be\u0010?\u001a\u0004\bf\u0010A\"\u0004\bg\u0010\nR\"\u0010l\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bi\u0010?\u001a\u0004\bj\u0010A\"\u0004\bk\u0010\nR\"\u0010p\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bm\u0010?\u001a\u0004\bn\u0010A\"\u0004\bo\u0010\nR\"\u0010t\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bq\u0010?\u001a\u0004\br\u0010A\"\u0004\bs\u0010\n¨\u0006w"}, d2 = {"Lnet/one97/paytm/homepage/viewmodel/SharedHomeVM;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "", "value", "", "aaT6EaG", "(Z)V", "Landroidx/lifecycle/AfGFIA;", "vY04b", "()Landroidx/lifecycle/AfGFIA;", "cS1hSU", "i8UtiT", "LOd/AAnYcst;", "actionModel", "q621agW", "(LOd/AAnYcst;)V", "Landroid/graphics/Point;", "point", "rOicYIrx", "(Landroid/graphics/Point;)V", "", "scrollState", "lJEvO", "(I)V", "Landroid/content/Context;", "context", "wsnPLH", "(Landroid/content/Context;)V", "Lkotlin/Pair;", "njNibPNp", "Landroidx/lifecycle/AfGFIA;", "lRish", "isScanBtnVisible", "vo5p9AUA", "mO2eijT", "isAdsSplashFinished", "gmzPK", "fxjjp3L", "isHomeFullySettle", "zYD7SXW6", "mdZSo", "actionLiveData", "Landroidx/lifecycle/ZKBAd;", "xINpNt2d", "Landroidx/lifecycle/ZKBAd;", "vZ7b2", "()Landroidx/lifecycle/ZKBAd;", "parentActionLiveData", "fdmP9GD", "lLajV96G", "isSFHomeFragmentOnResumed", "vskcqLTQ", "isHomeFragmentAtTop", "pz7TsV", "isHomeFragmentVisible", "dNE3s", "ueK9oLv", "homeSettleLiveData", "i2VlO", "Z", "n40GqHTQ", "()Z", "rGuJugJ", "enableTabClick", "", "zigsCJW", "bbHLTg0", "userNameLiveData", "ca3iT", "zY0gbzI", "setHeaderReminderEnabled", "(Landroidx/lifecycle/AfGFIA;)V", "isHeaderReminderEnabled", "", "bBHqyf", "Ljava/util/Map;", "pYrsb", "()Ljava/util/Map;", "themeMap", "xnFvJEz", "t6NhO2", "updateHeaderLiveData", "cOkM2", "hk3cm", "reloadAfterReloginLiveData", "sRtu3PUY", "pRC4y", "dispatchTouchEventLiveData", "ytgMq", "znIff", "viewpagerScrollStateChange", "Lnet/one97/storefront/view/viewmodel/SingleEventLiveData;", "lw3QOa", "Lnet/one97/storefront/view/viewmodel/SingleEventLiveData;", "p5ixf7A", "()Lnet/one97/storefront/view/viewmodel/SingleEventLiveData;", "secondaryTabSwipeEnabled", "qLTwSRg", "vtWRdB6", "setTooltipPresent", "isTooltipPresent", "kEFka3", "xaBTL6e", "hOufK", "isJarvisHomeSettled", "nhkrxQ", "lAA5v0F", "m8rcW6", "isLaunchTimeBottomTabClick", "gzG2nSGx", "kHUok5hr", "dQccS3", "isAppIconPopupVisible", "aunfN", "MY3jR", "home_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SharedHomeVM extends AndroidViewModel {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final Map themeMap;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public final AfGFIA reloadAfterReloginLiveData;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public AfGFIA isHeaderReminderEnabled;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final AfGFIA homeSettleLiveData;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final AfGFIA isSFHomeFragmentOnResumed;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final AfGFIA isHomeFullySettle;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public boolean isAppIconPopupVisible;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public boolean enableTabClick;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public boolean isJarvisHomeSettled;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public final SingleEventLiveData secondaryTabSwipeEnabled;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public boolean isLaunchTimeBottomTabClick;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final AfGFIA isScanBtnVisible;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public AfGFIA isHomeFragmentVisible;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public boolean isTooltipPresent;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public final ZKBAd dispatchTouchEventLiveData;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final AfGFIA isAdsSplashFinished;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public AfGFIA isHomeFragmentAtTop;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final ZKBAd parentActionLiveData;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final AfGFIA updateHeaderLiveData;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public final AfGFIA viewpagerScrollStateChange;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final AfGFIA actionLiveData;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final AfGFIA userNameLiveData;

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int lxTJQA = 8;
    public static final int c7YX1WU9 = 1001;
    public static final int unpHX = 1015;
    public static final int jac3rpKK = 1018;
    public static final int egwiL = 1019;
    public static final int hPPIn = 1020;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class AAnYcst extends AbstractCoroutineContextElement implements QChIE25g {
        public AAnYcst(QChIE25g.MY3jR mY3jR) {
            super(mY3jR);
        }

        @Override // kotlinx.coroutines.QChIE25g
        public void handleException(CoroutineContext coroutineContext, Throwable th2) {
            Objects.toString(th2);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.homepage.viewmodel.SharedHomeVM$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int eszJ2B0a() {
            return SharedHomeVM.unpHX;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Context context, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$context, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SFUtils.INSTANCE.deleteAllFilesInCacheDir(this.$context);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedHomeVM(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.isScanBtnVisible = new AfGFIA();
        this.isAdsSplashFinished = new AfGFIA();
        this.isHomeFullySettle = new AfGFIA();
        this.actionLiveData = new AfGFIA();
        this.parentActionLiveData = new SingleEventLiveData();
        this.isSFHomeFragmentOnResumed = new AfGFIA();
        this.isHomeFragmentAtTop = new AfGFIA();
        this.isHomeFragmentVisible = new AfGFIA();
        this.homeSettleLiveData = new AfGFIA();
        this.userNameLiveData = new AfGFIA();
        this.isHeaderReminderEnabled = new AfGFIA();
        this.themeMap = new LinkedHashMap();
        this.updateHeaderLiveData = new AfGFIA();
        this.reloadAfterReloginLiveData = new AfGFIA();
        this.dispatchTouchEventLiveData = new SingleEventLiveData();
        this.viewpagerScrollStateChange = new AfGFIA();
        this.secondaryTabSwipeEnabled = new SingleEventLiveData();
    }

    public final void aaT6EaG(boolean value) {
        this.isHomeFragmentAtTop.setValue(Boolean.valueOf(value));
    }

    /* JADX INFO: renamed from: bbHLTg0, reason: from getter */
    public final AfGFIA getUserNameLiveData() {
        return this.userNameLiveData;
    }

    public final void cS1hSU(boolean value) {
        this.isHomeFragmentVisible.setValue(Boolean.valueOf(value));
    }

    public final void dQccS3(boolean z10) {
        this.isAppIconPopupVisible = z10;
    }

    /* JADX INFO: renamed from: fxjjp3L, reason: from getter */
    public final AfGFIA getIsHomeFullySettle() {
        return this.isHomeFullySettle;
    }

    public final void hOufK(boolean z10) {
        this.isJarvisHomeSettled = z10;
    }

    /* JADX INFO: renamed from: hk3cm, reason: from getter */
    public final AfGFIA getReloadAfterReloginLiveData() {
        return this.reloadAfterReloginLiveData;
    }

    /* JADX INFO: renamed from: i8UtiT, reason: from getter */
    public final AfGFIA getIsHomeFragmentVisible() {
        return this.isHomeFragmentVisible;
    }

    /* JADX INFO: renamed from: kHUok5hr, reason: from getter */
    public final boolean getIsAppIconPopupVisible() {
        return this.isAppIconPopupVisible;
    }

    /* JADX INFO: renamed from: lAA5v0F, reason: from getter */
    public final boolean getIsLaunchTimeBottomTabClick() {
        return this.isLaunchTimeBottomTabClick;
    }

    public final void lJEvO(int scrollState) {
        this.viewpagerScrollStateChange.setValue(Integer.valueOf(scrollState));
    }

    /* JADX INFO: renamed from: lLajV96G, reason: from getter */
    public final AfGFIA getIsSFHomeFragmentOnResumed() {
        return this.isSFHomeFragmentOnResumed;
    }

    /* JADX INFO: renamed from: lRish, reason: from getter */
    public final AfGFIA getIsScanBtnVisible() {
        return this.isScanBtnVisible;
    }

    public final void m8rcW6(boolean z10) {
        this.isLaunchTimeBottomTabClick = z10;
    }

    /* JADX INFO: renamed from: mO2eijT, reason: from getter */
    public final AfGFIA getIsAdsSplashFinished() {
        return this.isAdsSplashFinished;
    }

    /* JADX INFO: renamed from: mdZSo, reason: from getter */
    public final AfGFIA getActionLiveData() {
        return this.actionLiveData;
    }

    /* JADX INFO: renamed from: n40GqHTQ, reason: from getter */
    public final boolean getEnableTabClick() {
        return this.enableTabClick;
    }

    /* JADX INFO: renamed from: p5ixf7A, reason: from getter */
    public final SingleEventLiveData getSecondaryTabSwipeEnabled() {
        return this.secondaryTabSwipeEnabled;
    }

    /* JADX INFO: renamed from: pRC4y, reason: from getter */
    public final ZKBAd getDispatchTouchEventLiveData() {
        return this.dispatchTouchEventLiveData;
    }

    /* JADX INFO: renamed from: pYrsb, reason: from getter */
    public final Map getThemeMap() {
        return this.themeMap;
    }

    public final void q621agW(Od.AAnYcst actionModel) {
        Intrinsics.checkNotNullParameter(actionModel, "actionModel");
        ZKBAd zKBAd = this.parentActionLiveData;
        Intrinsics.checkNotNull(zKBAd, "null cannot be cast to non-null type androidx.lifecycle.MutableLiveData<net.one97.paytm.homepage.model.actionmodel.HomeParentActionModel>");
        ((AfGFIA) zKBAd).postValue(actionModel);
    }

    public final void rGuJugJ(boolean z10) {
        this.enableTabClick = z10;
    }

    public final void rOicYIrx(Point point) {
        Intrinsics.checkNotNullParameter(point, "point");
        ZKBAd zKBAd = this.parentActionLiveData;
        Intrinsics.checkNotNull(zKBAd, "null cannot be cast to non-null type androidx.lifecycle.MutableLiveData<net.one97.paytm.homepage.model.actionmodel.HomeParentActionModel>");
        int i10 = hPPIn;
        HashMap map = new HashMap();
        map.put(SFConstants.FLOATING_NAV_POINT, point);
        Unit unit = Unit.INSTANCE;
        ((AfGFIA) zKBAd).setValue(new Od.AAnYcst(i10, map));
    }

    /* JADX INFO: renamed from: t6NhO2, reason: from getter */
    public final AfGFIA getUpdateHeaderLiveData() {
        return this.updateHeaderLiveData;
    }

    /* JADX INFO: renamed from: ueK9oLv, reason: from getter */
    public final AfGFIA getHomeSettleLiveData() {
        return this.homeSettleLiveData;
    }

    /* JADX INFO: renamed from: vY04b, reason: from getter */
    public final AfGFIA getIsHomeFragmentAtTop() {
        return this.isHomeFragmentAtTop;
    }

    /* JADX INFO: renamed from: vZ7b2, reason: from getter */
    public final ZKBAd getParentActionLiveData() {
        return this.parentActionLiveData;
    }

    /* JADX INFO: renamed from: vtWRdB6, reason: from getter */
    public final boolean getIsTooltipPresent() {
        return this.isTooltipPresent;
    }

    public final void wsnPLH(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), Q5YIo.aXYSYCVY().plus(new AAnYcst(QChIE25g.mK94T)), null, new RFQ3AA8(context, null), 2, null);
    }

    /* JADX INFO: renamed from: xaBTL6e, reason: from getter */
    public final boolean getIsJarvisHomeSettled() {
        return this.isJarvisHomeSettled;
    }

    /* JADX INFO: renamed from: zY0gbzI, reason: from getter */
    public final AfGFIA getIsHeaderReminderEnabled() {
        return this.isHeaderReminderEnabled;
    }

    /* JADX INFO: renamed from: znIff, reason: from getter */
    public final AfGFIA getViewpagerScrollStateChange() {
        return this.viewpagerScrollStateChange;
    }
}
