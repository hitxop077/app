package net.one97.paytm.homepage.helper;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.AfGFIA;
import com.paytm.network.CJRCommonNetworkCall;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.home.ITabFragment;
import net.one97.paytm.homepage.fragment.LV4CzgpJ;
import net.one97.paytm.homepage.fragment.SFHomeFragment;
import net.one97.paytm.homepage.viewmodel.SFHomeVM;
import net.one97.paytm.searchv2.ui.FJRSearchFragment;
import net.one97.paytm.utils.TPlO3;
import net.one97.storefront.client.SFCacheDataType;
import net.one97.storefront.client.SFContainer;
import net.one97.storefront.client.SFVerticalCacheData;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.MetaLayout;
import net.one97.storefront.modal.sfcommon.Page;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.threading.Task;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFCacheUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.view.fragment.SFBrowseCategoryFragment;
import net.one97.storefront.view.viewmodel.HomeResponse;
import net.one97.storefront.widgets.callback.ISFContainerDataProvider;
import net.one97.storefront.widgets.component.tooltip.TooltipViewProvider;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Jg4Z0Io9 {
    public static boolean aXYSYCVY;
    public static final AfGFIA bsO5Vo;
    public static String dUI84;
    public static boolean eLbhX59K;
    public static final Jg4Z0Io9 eszJ2B0a;
    public static yc.AAnYcst.MY3jR ivfTYNl;
    public static final Lazy jAM6dcNA;
    public static final JQAVH mTWLV;
    public static boolean n84TFkA9;
    public static String oZ7qYn;
    public static HashMap osx7Pl0E;
    public static final Lazy oyaOvpOs;
    public static boolean q1ORKN;
    public static boolean qLLw0g;
    public static final Lazy rJCQt16;
    public static final Lazy rjljd6i;
    public static final Lazy rtsRj;
    public static final int sMxPLer;
    public static boolean uTIfLNK0;
    public static String uYRSwDm;
    public static MetaLayout yxejkub;
    public static final Lazy zDWsfFRp;
    public static final Lazy zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[yc.AAnYcst.MY3jR.values().length];
            try {
                iArr[yc.AAnYcst.MY3jR.DOODLE_HOME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[yc.AAnYcst.MY3jR.DARK_DOODLE_HOME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[yc.AAnYcst.MY3jR.DOODLE_BOTTOM_HOME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[yc.AAnYcst.MY3jR.DARK_DOODLE_BOTTOM_HOME.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            eszJ2B0a = iArr;
        }
    }

    static {
        Jg4Z0Io9 jg4Z0Io9 = new Jg4Z0Io9();
        eszJ2B0a = jg4Z0Io9;
        zDWsfFRp = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.homepage.helper.Lx1jI
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Jg4Z0Io9.jNLC3lHE();
            }
        });
        ivfTYNl = yc.AAnYcst.MY3jR.DOODLE_HOME;
        osx7Pl0E = new HashMap();
        rjljd6i = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.homepage.helper.VVpVRy
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Jg4Z0Io9.dhljW();
            }
        });
        zPJpxWz = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.homepage.helper.SFMiYa
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Jg4Z0Io9.q1ORKN();
            }
        });
        uYRSwDm = "";
        mTWLV = new JQAVH();
        rJCQt16 = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.homepage.helper.U080F
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Jg4Z0Io9.aB0u11();
            }
        });
        jAM6dcNA = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.homepage.helper.VI3TfJlk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Jg4Z0Io9.yiLiUsMh();
            }
        });
        rtsRj = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.homepage.helper.Gyx10a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Jg4Z0Io9.gOqrBax();
            }
        });
        oyaOvpOs = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.homepage.helper.NUIvmoc
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Jg4Z0Io9.bzHsCEa();
            }
        });
        n84TFkA9 = true;
        akPTh9t(jg4Z0Io9, false, "HomeTabHelper init()", 1, null);
        bsO5Vo = new AfGFIA();
        sMxPLer = 8;
    }

    public static final Map aB0u11() {
        return new LinkedHashMap();
    }

    public static /* synthetic */ void akPTh9t(Jg4Z0Io9 jg4Z0Io9, boolean z10, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            str = "";
        }
        jg4Z0Io9.wZvYQ(z10, str);
    }

    public static final void ax4dV(String str, boolean z10) {
        String str2 = str.equals(SFConstants.UI_TYPE_DARK) ? "key_dark_bottom_tab_user" : "key_light_bottom_tab_user";
        Context context = SFArtifact.getInstance().getContext();
        if (context != null) {
            C6.AAnYcst.aXYSYCVY.dUI84(context, CJRCommonNetworkCall.VerticalId.HOME, p497q7.U080F.LAUNCH).eImdmIyv(str2, z10, false);
        }
    }

    public static final N1vNRFSd bzHsCEa() {
        return new N1vNRFSd();
    }

    public static final ArrayList dhljW() {
        return new ArrayList();
    }

    public static final Map gOqrBax() {
        return new LinkedHashMap();
    }

    public static final void htsFy() {
        mTWLV.setValue(Integer.valueOf(qLLw0g ? 1 : 0));
    }

    public static final HashMap jNLC3lHE() {
        return new HashMap();
    }

    public static final void k1RnCK1W(String str) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("event_action", "file_reading_failed_bottom_nav");
        map.put(GAUtil.EVENT, "custom_event");
        map.put("event_label", str);
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, SFArtifact.getInstance().getContext());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [kotlin.jvm.internal.DefaultConstructorMarker] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void oqgjooY(String str, boolean z10) {
        Object objM429constructorimpl;
        boolean zQ1ORKN;
        String strRJCQt16;
        Object objM429constructorimpl2;
        p740yc.LNd998w lNd998wELbhX59K;
        boolean zQ1ORKN2;
        q1ORKN = false;
        Jg4Z0Io9 jg4Z0Io9 = eszJ2B0a;
        jg4Z0Io9.jdF33N().aXYSYCVY();
        boolean zPXVfQS = jg4Z0Io9.pXVfQS();
        SFCacheUtils.INSTANCE.updateVerticalData(new SFVerticalCacheData(p497q7.SFMiYa.IS_DARK_ENABLED, new SFCacheDataType.BooleanTypeSF(zPXVfQS), true));
        q1ORKN = zPXVfQS;
        int i10 = 2;
        ?? url = 0;
        int i11 = -1;
        if (zPXVfQS) {
            try {
                Result.Companion companion = Result.INSTANCE;
                C6.AAnYcst.MY3jR mY3jR = C6.AAnYcst.aXYSYCVY;
                Context contextJAM6dcNA = jg4Z0Io9.jAM6dcNA();
                Intrinsics.checkNotNullExpressionValue(contextJAM6dcNA, "<get-appContext>(...)");
                objM429constructorimpl = Result.m429constructorimpl(Boolean.valueOf(C6.AAnYcst.q1ORKN(mY3jR.dUI84(contextJAM6dcNA, CJRCommonNetworkCall.VerticalId.HOME, p497q7.U080F.LAUNCH), "key_dark_bottom_tab_user", false, false, 4, null) && jg4Z0Io9.yxejkub("_dark") && jg4Z0Io9.rCZ0V("_dark")));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m432exceptionOrNullimpl(objM429constructorimpl) != null) {
                objM429constructorimpl = Boolean.FALSE;
            }
            qLLw0g = ((Boolean) objM429constructorimpl).booleanValue();
            if (p740yc.RFQ3AA8.eLbhX59K().rJCQt16() || p740yc.RFQ3AA8.eLbhX59K().rjljd6i()) {
                C6.AAnYcst.MY3jR mY3jR2 = C6.AAnYcst.aXYSYCVY;
                Context context = SFArtifact.getInstance().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                zQ1ORKN = C6.AAnYcst.q1ORKN(mY3jR2.dUI84(context, CJRCommonNetworkCall.VerticalId.HOME, p497q7.U080F.LAUNCH), "ignoreDarkBottomTabMock", false, false, 4, null);
            } else {
                zQ1ORKN = false;
            }
            if (!qLLw0g || zQ1ORKN) {
                qLLw0g = false;
                TPlO3.MY3jR mY3jR3 = TPlO3.eszJ2B0a;
                Context context2 = SFArtifact.getInstance().getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                ivfTYNl = mY3jR3.eszJ2B0a(context2);
                osx7Pl0E.put(-1, new Nd.N1vNRFSd(i11, false ? 1 : 0, i10, url));
                Jg4Z0Io9 jg4Z0Io10 = eszJ2B0a;
                jg4Z0Io10.fk0tr().clear();
                HashMap mapFk0tr = jg4Z0Io10.fk0tr();
                if (mapFk0tr.get(-1) == null) {
                    Nd.N1vNRFSd n1vNRFSd = (Nd.N1vNRFSd) osx7Pl0E.get(-1);
                    url = n1vNRFSd != null ? n1vNRFSd.getUrl() : 0;
                    mapFk0tr.put(-1, new ItX6BnZf(-1, url != 0 ? url : ""));
                }
                jg4Z0Io10.ajI4U(z10);
            } else {
                ivfTYNl = yc.AAnYcst.MY3jR.DARK_DOODLE_BOTTOM_HOME;
                Jg4Z0Io9 jg4Z0Io11 = eszJ2B0a;
                jg4Z0Io11.egsKh().clear();
                ArrayList arrayListEgsKh = jg4Z0Io11.egsKh();
                int size = osx7Pl0E.size();
                for (int i12 = 0; i12 < size; i12++) {
                    Nd.N1vNRFSd n1vNRFSd2 = (Nd.N1vNRFSd) osx7Pl0E.get(Integer.valueOf(i12));
                    if (n1vNRFSd2 != null) {
                        arrayListEgsKh.add(n1vNRFSd2);
                    }
                }
                if ((p740yc.RFQ3AA8.eLbhX59K().rJCQt16() || p740yc.RFQ3AA8.eLbhX59K().rjljd6i()) && (strRJCQt16 = p740yc.RFQ3AA8.aXYSYCVY().rJCQt16(eszJ2B0a.jAM6dcNA(), "mockDarkLandingScreen", null)) != null && !StringsKt.equals("default", strRJCQt16, true) && Intrinsics.areEqual(strRJCQt16, SFConstants.UI_TYPE_DARK)) {
                    ivfTYNl = yc.AAnYcst.MY3jR.DARK_DOODLE_BOTTOM_HOME;
                }
                Jg4Z0Io9 jg4Z0Io12 = eszJ2B0a;
                jg4Z0Io12.e13FQ6();
                jg4Z0Io12.fk0tr().clear();
                uTIfLNK0 = false;
                jg4Z0Io12.ajI4U(z10);
            }
        } else {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                C6.AAnYcst.MY3jR mY3jR4 = C6.AAnYcst.aXYSYCVY;
                Context contextJAM6dcNA2 = jg4Z0Io9.jAM6dcNA();
                Intrinsics.checkNotNullExpressionValue(contextJAM6dcNA2, "<get-appContext>(...)");
                objM429constructorimpl2 = Result.m429constructorimpl(Boolean.valueOf(C6.AAnYcst.q1ORKN(mY3jR4.dUI84(contextJAM6dcNA2, CJRCommonNetworkCall.VerticalId.HOME, p497q7.U080F.LAUNCH), "key_light_bottom_tab_user", false, false, 4, null) && jg4Z0Io9.yxejkub("_light") && jg4Z0Io9.rCZ0V("_light")));
            } catch (Throwable th3) {
                Result.Companion companion4 = Result.INSTANCE;
                objM429constructorimpl2 = Result.m429constructorimpl(ResultKt.createFailure(th3));
            }
            if (Result.m432exceptionOrNullimpl(objM429constructorimpl2) != null) {
                objM429constructorimpl2 = Boolean.FALSE;
            }
            qLLw0g = ((Boolean) objM429constructorimpl2).booleanValue();
            SFCacheUtils.INSTANCE.updateVerticalData(new SFVerticalCacheData("nonTabUser", new SFCacheDataType.BooleanTypeSF(!qLLw0g), false));
            p740yc.LNd998w lNd998wELbhX59K2 = p740yc.RFQ3AA8.eLbhX59K();
            if ((lNd998wELbhX59K2 == null || !lNd998wELbhX59K2.rJCQt16()) && ((lNd998wELbhX59K = p740yc.RFQ3AA8.eLbhX59K()) == null || !lNd998wELbhX59K.rjljd6i())) {
                zQ1ORKN2 = false;
            } else {
                C6.AAnYcst.MY3jR mY3jR5 = C6.AAnYcst.aXYSYCVY;
                Context context3 = SFArtifact.getInstance().getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                zQ1ORKN2 = C6.AAnYcst.q1ORKN(mY3jR5.dUI84(context3, CJRCommonNetworkCall.VerticalId.HOME, p497q7.U080F.LAUNCH), "ignoreLightBottomTabMock", false, false, 4, null);
            }
            if (!qLLw0g || zQ1ORKN2) {
                qLLw0g = false;
                ivfTYNl = yc.AAnYcst.MY3jR.DOODLE_HOME;
                osx7Pl0E.put(-1, new Nd.N1vNRFSd(i11, false ? 1 : 0, i10, url));
                Jg4Z0Io9 jg4Z0Io13 = eszJ2B0a;
                jg4Z0Io13.fk0tr().clear();
                HashMap mapFk0tr2 = jg4Z0Io13.fk0tr();
                if (mapFk0tr2.get(-1) == null) {
                    Nd.N1vNRFSd n1vNRFSd3 = (Nd.N1vNRFSd) osx7Pl0E.get(-1);
                    String url2 = n1vNRFSd3 != null ? n1vNRFSd3.getUrl() : null;
                    mapFk0tr2.put(-1, new ItX6BnZf(-1, url2 != null ? url2 : ""));
                }
                jg4Z0Io13.ajI4U(z10);
            } else {
                ivfTYNl = yc.AAnYcst.MY3jR.DOODLE_BOTTOM_HOME;
                Jg4Z0Io9 jg4Z0Io14 = eszJ2B0a;
                jg4Z0Io14.egsKh().clear();
                ArrayList arrayListEgsKh2 = jg4Z0Io14.egsKh();
                int size2 = osx7Pl0E.size();
                for (int i13 = 0; i13 < size2; i13++) {
                    Nd.N1vNRFSd n1vNRFSd4 = (Nd.N1vNRFSd) osx7Pl0E.get(Integer.valueOf(i13));
                    if (n1vNRFSd4 != null) {
                        arrayListEgsKh2.add(n1vNRFSd4);
                    }
                }
                Jg4Z0Io9 jg4Z0Io15 = eszJ2B0a;
                jg4Z0Io15.e13FQ6();
                jg4Z0Io15.fk0tr().clear();
                uTIfLNK0 = false;
                jg4Z0Io15.ajI4U(z10);
            }
        }
        Jg4Z0Io9 jg4Z0Io16 = eszJ2B0a;
        jg4Z0Io16.pGHyP();
        jg4Z0Io16.jdF33N().eszJ2B0a(new net.one97.paytm.homepage.helper.RFQ3AA8(LNd998w.BEGIN_PROCESSING, jg4Z0Io16.ydGaB1bU(qLLw0g ? 0 : -1)));
        Task.runOnMainThread(new Runnable() { // from class: net.one97.paytm.homepage.helper.AXWzg4r
            @Override // java.lang.Runnable
            public final void run() {
                Jg4Z0Io9.htsFy();
            }
        });
    }

    public static final Context q1ORKN() {
        return SFArtifact.getInstance().getContext();
    }

    public static /* synthetic */ String rJCQt16(Jg4Z0Io9 jg4Z0Io9, String str, String str2, String str3, SFContainer sFContainer, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            sFContainer = null;
        }
        return jg4Z0Io9.mTWLV(str, str2, str3, sFContainer);
    }

    public static /* synthetic */ String wtGiK9b(Jg4Z0Io9 jg4Z0Io9, String str, SFContainer sFContainer, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            sFContainer = null;
        }
        return jg4Z0Io9.nyeBEo(str, sFContainer);
    }

    public static final Map yiLiUsMh() {
        return new LinkedHashMap();
    }

    public final ItX6BnZf aNB31q(SFHomeFragment sFHomeFragment) {
        Intrinsics.checkNotNullParameter(sFHomeFragment, "<this>");
        HashMap mapFk0tr = fk0tr();
        Integer numValueOf = Integer.valueOf(sFHomeFragment.qD9SsQx());
        Object obj = mapFk0tr.get(numValueOf);
        if (obj == null) {
            int iQD9SsQx = sFHomeFragment.qD9SsQx();
            HashMap map = osx7Pl0E;
            Integer numValueOf2 = Integer.valueOf(sFHomeFragment.qD9SsQx());
            Object n1vNRFSd = map.get(numValueOf2);
            if (n1vNRFSd == null) {
                n1vNRFSd = new Nd.N1vNRFSd(sFHomeFragment.qD9SsQx(), false, 2, null);
                map.put(numValueOf2, n1vNRFSd);
            }
            ItX6BnZf itX6BnZf = new ItX6BnZf(iQD9SsQx, ((Nd.N1vNRFSd) n1vNRFSd).getUrl());
            mapFk0tr.put(numValueOf, itX6BnZf);
            obj = itX6BnZf;
        }
        return (ItX6BnZf) obj;
    }

    public final void ajI4U(boolean z10) {
        if (z10) {
            bsO5Vo.postValue(Integer.valueOf(egsKh().hashCode()));
        }
    }

    public final void asrpyB(final String str) {
        AsyncTask.THREAD_POOL_EXECUTOR.execute(new Runnable() { // from class: net.one97.paytm.homepage.helper.Bv3FS
            @Override // java.lang.Runnable
            public final void run() {
                Jg4Z0Io9.k1RnCK1W(str);
            }
        });
    }

    public final boolean baBvqf() {
        return q1ORKN;
    }

    public final MY3jR bsO5Vo() {
        return new MY3jR();
    }

    public final Map c1pvtY() {
        return (Map) jAM6dcNA.getValue();
    }

    public final void cNOKsX(boolean z10) {
        uTIfLNK0 = z10;
    }

    public final List ceTXybVl() {
        return CollectionsKt.toList(egsKh());
    }

    public final boolean cn2fu() {
        return qLLw0g;
    }

    public final MetaLayout d3penA() {
        return yxejkub;
    }

    public final void e13FQ6() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int size = egsKh().size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(((Nd.N1vNRFSd) egsKh().get(i10)).getAltImageUrl());
            arrayList2.add(((Nd.N1vNRFSd) egsKh().get(i10)).getImageUrl());
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            eszJ2B0a.yRhi0ouT((String) it2.next());
        }
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            eszJ2B0a.yRhi0ouT((String) it3.next());
        }
    }

    public final String eImdmIyv(String str) {
        String strSMxPLer;
        Context contextJAM6dcNA = jAM6dcNA();
        return (contextJAM6dcNA == null || (strSMxPLer = C6.AAnYcst.sMxPLer(C6.AAnYcst.aXYSYCVY.dUI84(contextJAM6dcNA, CJRCommonNetworkCall.VerticalId.HOME, p497q7.U080F.LAUNCH), str, "", false, 4, null)) == null) ? "" : strSMxPLer;
    }

    public final boolean eTQUrp(String str) {
        Context contextJAM6dcNA = jAM6dcNA();
        return contextJAM6dcNA != null && C6.AAnYcst.q1ORKN(C6.AAnYcst.aXYSYCVY.dUI84(contextJAM6dcNA, CJRCommonNetworkCall.VerticalId.HOME, p497q7.U080F.LAUNCH), str, false, false, 4, null);
    }

    public final ArrayList egsKh() {
        return (ArrayList) rjljd6i.getValue();
    }

    public final ItX6BnZf f4bPf() {
        if (fk0tr().containsKey(-1)) {
            return (ItX6BnZf) fk0tr().get(-1);
        }
        return null;
    }

    public final ItX6BnZf fIz14cTt(net.one97.paytm.homepage.repository.LNd998w lNd998w) {
        Intrinsics.checkNotNullParameter(lNd998w, "<this>");
        HashMap mapFk0tr = fk0tr();
        Integer numValueOf = Integer.valueOf(lNd998w.dUI84());
        Object obj = mapFk0tr.get(numValueOf);
        if (obj == null) {
            int iDUI84 = lNd998w.dUI84();
            HashMap map = osx7Pl0E;
            Integer numValueOf2 = Integer.valueOf(lNd998w.dUI84());
            Object n1vNRFSd = map.get(numValueOf2);
            if (n1vNRFSd == null) {
                n1vNRFSd = new Nd.N1vNRFSd(lNd998w.dUI84(), false, 2, null);
                map.put(numValueOf2, n1vNRFSd);
            }
            ItX6BnZf itX6BnZf = new ItX6BnZf(iDUI84, ((Nd.N1vNRFSd) n1vNRFSd).getUrl());
            mapFk0tr.put(numValueOf, itX6BnZf);
            obj = itX6BnZf;
        }
        return (ItX6BnZf) obj;
    }

    public final HashMap fk0tr() {
        return (HashMap) zDWsfFRp.getValue();
    }

    public final Fragment gA0EO() {
        int i10 = AAnYcst.eszJ2B0a[ivfTYNl.ordinal()];
        if (i10 != 1) {
            return i10 != 2 ? new LV4CzgpJ() : new LV4CzgpJ();
        }
        return new LV4CzgpJ();
    }

    public final boolean gbFHS2() {
        return uTIfLNK0;
    }

    public final String hOK23P5() {
        int i10 = AAnYcst.eszJ2B0a[ivfTYNl.ordinal()];
        if (i10 == 1) {
            return "DOODLE_HOME";
        }
        if (i10 == 2) {
            return "DARK_DOODLE_HOME";
        }
        if (i10 != 3) {
            return i10 != 4 ? "" : "DARK_DOODLE_BOTTOM_HOME";
        }
        return "DOODLE_BOTTOM_HOME";
    }

    public final void iQPti(HomeResponse homeResponse, String str) {
        List<Page> page;
        List<View> views;
        String bgColorForNonRV;
        Item item;
        if (homeResponse == null || (page = homeResponse.getPage()) == null) {
            return;
        }
        for (Page page2 : page) {
            if (page2 != null && (views = page2.getViews()) != null) {
                boolean z10 = false;
                int i10 = 0;
                for (Object obj : views) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    View view = (View) obj;
                    DefaultConstructorMarker defaultConstructorMarker = null;
                    if (StringsKt.equals("smart-icon-bottom-nav", view != null ? view.getType() : null, false)) {
                        HashMap map = new HashMap();
                        view.setItemData(false);
                        n84TFkA9 = true;
                        if (view.getPropertiesMap() != null && view.getPropertiesMap().get((Object) "bottom_tab_scroll_enabled") != null) {
                            n84TFkA9 = !view.getPropertiesMap().getBoolean("bottom_tab_scroll_enabled");
                        }
                        LogUtils.d("HomeTabHelper", "isStickyBottomTab == " + n84TFkA9);
                        List<Item> items = view.getItems();
                        int size = items != null ? items.size() : 0;
                        int i12 = 0;
                        for (int i13 = 0; i13 < size; i13++) {
                            List<Item> items2 = view.getItems();
                            if (items2 != null && (item = items2.get(i13)) != null) {
                                Integer numValueOf = Integer.valueOf(i12);
                                Nd.N1vNRFSd n1vNRFSd = new Nd.N1vNRFSd(i12, z10, 2, defaultConstructorMarker);
                                n1vNRFSd.setUrl(item.getMUrl());
                                n1vNRFSd.setUrlType(item.getUrlType());
                                n1vNRFSd.setImageUrl(item.getmImageUrl());
                                String str2 = item.getmAltImageUrl();
                                if (str2 == null) {
                                    str2 = "";
                                }
                                n1vNRFSd.setAltImageUrl(str2);
                                n1vNRFSd.setName(item.getmName());
                                String tag = item.getTag();
                                n1vNRFSd.setTag(tag != null ? tag : "");
                                n1vNRFSd.setShowBottomNav(item.getShowBottomNav());
                                n1vNRFSd.setItem(item);
                                n1vNRFSd.setLoginRequired(item.getLoginRequired());
                                Unit unit = Unit.INSTANCE;
                                map.put(numValueOf, n1vNRFSd);
                                i12++;
                            }
                        }
                        osx7Pl0E = map;
                        MetaLayout metaLayout = view.getmMetaLayout();
                        if (metaLayout != null && (bgColorForNonRV = metaLayout.getBgColorForNonRV()) != null) {
                            uYRSwDm = bgColorForNonRV;
                        }
                        MetaLayout metaLayout2 = view.getmMetaLayout();
                        if (metaLayout2 != null) {
                            yxejkub = metaLayout2;
                        }
                    }
                    i10 = i11;
                }
            }
        }
    }

    public final Context jAM6dcNA() {
        return (Context) zPJpxWz.getValue();
    }

    public final N1vNRFSd jdF33N() {
        return (N1vNRFSd) oyaOvpOs.getValue();
    }

    public final int m7KrVcu(String deeplink) {
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        Integer num = (Integer) mTWLV.getValue();
        if (num == null || num.intValue() != 1) {
            return -1;
        }
        int i10 = 0;
        for (Object obj : ceTXybVl()) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (((Nd.N1vNRFSd) obj).getTag().equals(deeplink)) {
                return i10;
            }
            i10 = i11;
        }
        return -1;
    }

    public final Map mK94T() {
        return (Map) rtsRj.getValue();
    }

    public final String mTWLV(String feature, String url, String index, SFContainer sFContainer) {
        Object objM429constructorimpl;
        Intrinsics.checkNotNullParameter(feature, "feature");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(index, "index");
        try {
            Result.Companion companion = Result.INSTANCE;
            Uri uri = Uri.parse(url);
            objM429constructorimpl = Result.m429constructorimpl(uri != null ? uri.getLastPathSegment() : null);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Object obj = index;
        if (Result.m432exceptionOrNullimpl(objM429constructorimpl) == null) {
            obj = objM429constructorimpl;
        }
        return feature + obj + oFBLnx7(sFContainer);
    }

    public final net.one97.paytm.homepage.utils.Lx1jI myMyVU(SFHomeFragment sFHomeFragment) {
        Intrinsics.checkNotNullParameter(sFHomeFragment, "<this>");
        return ydGaB1bU(sFHomeFragment.qD9SsQx()).rjljd6i();
    }

    public final JQAVH n84TFkA9() {
        return mTWLV;
    }

    public final String nyeBEo(String str, SFContainer sFContainer) {
        String strSMxPLer;
        String str2 = oFBLnx7(sFContainer) ? SFConstants.UI_TYPE_DARK : "light";
        Context contextJAM6dcNA = jAM6dcNA();
        return (contextJAM6dcNA == null || (strSMxPLer = C6.AAnYcst.sMxPLer(C6.AAnYcst.aXYSYCVY.dUI84(contextJAM6dcNA, CJRCommonNetworkCall.VerticalId.HOME, p497q7.U080F.LAUNCH), str, str2, false, 4, null)) == null) ? str2 : strSMxPLer;
    }

    public final boolean oFBLnx7(SFContainer sFContainer) {
        ISFContainerDataProvider iSFContainerDataProvider = sFContainer instanceof ISFContainerDataProvider ? (ISFContainerDataProvider) sFContainer : null;
        return iSFContainerDataProvider != null && iSFContainerDataProvider.isPaytmDarkEnabled();
    }

    public final String oyaOvpOs() {
        return uYRSwDm;
    }

    public final void pGHyP() {
        net.one97.paytm.homepage.utils.Lx1jI lx1jIRjljd6i;
        Context contextJAM6dcNA = jAM6dcNA();
        if (contextJAM6dcNA == null) {
            return;
        }
        ItX6BnZf itX6BnZfF4bPf = f4bPf();
        SFContainer sFContainerJAM6dcNA = (itX6BnZfF4bPf == null || (lx1jIRjljd6i = itX6BnZfF4bPf.rjljd6i()) == null) ? null : lx1jIRjljd6i.jAM6dcNA(contextJAM6dcNA);
        net.one97.paytm.homepage.utils.Lx1jI.MY3jR mY3jR = net.one97.paytm.homepage.utils.Lx1jI.ivfTYNl;
        String strMTWLV = mTWLV("header_theme", mY3jR.uTIfLNK0(contextJAM6dcNA), "-1", sFContainerJAM6dcNA);
        String strMTWLV2 = mTWLV("gradient_bg_color", mY3jR.uTIfLNK0(contextJAM6dcNA), "-1", sFContainerJAM6dcNA);
        String strMTWLV3 = mTWLV("new_tool_bar_header", mY3jR.uTIfLNK0(contextJAM6dcNA), "-1", sFContainerJAM6dcNA);
        rrOpSI().put(-1, nyeBEo(strMTWLV, sFContainerJAM6dcNA));
        c1pvtY().put(-1, eImdmIyv(strMTWLV2));
        mK94T().put(-1, Boolean.valueOf(eTQUrp(strMTWLV3)));
        if (qLLw0g) {
            int i10 = 0;
            for (Object obj : egsKh()) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Nd.N1vNRFSd n1vNRFSd = (Nd.N1vNRFSd) obj;
                if (StringsKt.equals(n1vNRFSd.getUrlType(), "homepage", true)) {
                    Jg4Z0Io9 jg4Z0Io9 = eszJ2B0a;
                    String strRJCQt16 = rJCQt16(jg4Z0Io9, "header_theme", n1vNRFSd.getUrl(), String.valueOf(i10), null, 8, null);
                    String strRJCQt17 = rJCQt16(jg4Z0Io9, "gradient_bg_color", n1vNRFSd.getUrl(), String.valueOf(i10), null, 8, null);
                    String strRJCQt18 = rJCQt16(jg4Z0Io9, "new_tool_bar_header", n1vNRFSd.getUrl(), String.valueOf(i10), null, 8, null);
                    jg4Z0Io9.rrOpSI().put(Integer.valueOf(i10), wtGiK9b(jg4Z0Io9, strRJCQt16, null, 2, null));
                    jg4Z0Io9.c1pvtY().put(Integer.valueOf(i10), jg4Z0Io9.eImdmIyv(strRJCQt17));
                    jg4Z0Io9.mK94T().put(Integer.valueOf(i10), Boolean.valueOf(jg4Z0Io9.eTQUrp(strRJCQt18)));
                }
                i10 = i11;
            }
        }
    }

    public final void pIeOLUO0(boolean z10) {
        eLbhX59K = z10;
    }

    public final boolean pXVfQS() {
        p740yc.MY3jR mY3jRAXYSYCVY = p740yc.RFQ3AA8.aXYSYCVY();
        Boolean boolValueOf = mY3jRAXYSYCVY != null ? Boolean.valueOf(mY3jRAXYSYCVY.isDarkThemeEnabled(jAM6dcNA())) : null;
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    public final boolean qCP0O() {
        return aXYSYCVY;
    }

    public final boolean rCZ0V(String str) {
        HomeResponse homeResponseIvfTYNl;
        int size;
        int size2;
        int size3;
        try {
            String str2 = "";
            String str3 = dUI84;
            HomeResponse homeResponseIvfTYNl2 = null;
            if (str3 != null) {
                net.one97.paytm.homepage.utils.N1vNRFSd n1vNRFSd = net.one97.paytm.homepage.utils.N1vNRFSd.eszJ2B0a;
                Context contextJAM6dcNA = eszJ2B0a.jAM6dcNA();
                Intrinsics.checkNotNullExpressionValue(contextJAM6dcNA, "<get-appContext>(...)");
                homeResponseIvfTYNl = n1vNRFSd.ivfTYNl(contextJAM6dcNA, str3);
            } else {
                homeResponseIvfTYNl = null;
            }
            if (homeResponseIvfTYNl != null) {
                iQPti(homeResponseIvfTYNl, str);
            }
            if (homeResponseIvfTYNl == null || 3 > (size3 = osx7Pl0E.size()) || size3 > Integer.MAX_VALUE) {
                String str4 = oZ7qYn;
                if (str4 != null) {
                    net.one97.paytm.homepage.utils.N1vNRFSd n1vNRFSd2 = net.one97.paytm.homepage.utils.N1vNRFSd.eszJ2B0a;
                    Context contextJAM6dcNA2 = eszJ2B0a.jAM6dcNA();
                    Intrinsics.checkNotNullExpressionValue(contextJAM6dcNA2, "<get-appContext>(...)");
                    homeResponseIvfTYNl2 = n1vNRFSd2.ivfTYNl(contextJAM6dcNA2, str4);
                }
                if (homeResponseIvfTYNl2 != null) {
                    eszJ2B0a.iQPti(homeResponseIvfTYNl2, str);
                }
                str2 = "secondary_cache_used";
                homeResponseIvfTYNl = homeResponseIvfTYNl2;
            }
            if (homeResponseIvfTYNl == null || 3 > (size2 = osx7Pl0E.size()) || size2 > Integer.MAX_VALUE) {
                str2 = "both_cache_failed";
                zgyCN88q(false, str);
            }
            if (str2.length() > 0) {
                asrpyB(str2);
            }
            return homeResponseIvfTYNl != null && 3 <= (size = osx7Pl0E.size()) && size <= Integer.MAX_VALUE;
        } catch (Exception e10) {
            e10.getMessage();
            return false;
        }
    }

    public final Map rrOpSI() {
        return (Map) rJCQt16.getValue();
    }

    public final AfGFIA rtsRj() {
        return bsO5Vo;
    }

    public final ITabFragment sMxPLer(Nd.N1vNRFSd bottomTab, TooltipViewProvider tooltipViewProvider, int i10) {
        Intrinsics.checkNotNullParameter(bottomTab, "bottomTab");
        if (bottomTab.getUrlType().equals("homepage")) {
            LV4CzgpJ lV4CzgpJ = new LV4CzgpJ();
            lV4CzgpJ.ixjriGg(tooltipViewProvider);
            return lV4CzgpJ;
        }
        if (p497q7.SFMiYa.URL_TYPE_HOMEPAGE_SCAN.equals(bottomTab.getUrlType())) {
            return bsO5Vo();
        }
        if ("search".equals(bottomTab.getUrlType())) {
            Bundle bundle = new Bundle();
            bundle.putString("deeplink", bottomTab.getUrl());
            FJRSearchFragment fJRSearchFragment = new FJRSearchFragment();
            fJRSearchFragment.setArguments(bundle);
            return fJRSearchFragment;
        }
        if (!"paytmmore".equals(bottomTab.getUrlType())) {
            if (bottomTab.getShowBottomNav()) {
                return null;
            }
            return bsO5Vo();
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString("deeplink", bottomTab.getUrl());
        SFBrowseCategoryFragment sFBrowseCategoryFragment = new SFBrowseCategoryFragment();
        sFBrowseCategoryFragment.setArguments(bundle2);
        return sFBrowseCategoryFragment;
    }

    public final ItX6BnZf sVizei(SFHomeVM sFHomeVM) {
        Intrinsics.checkNotNullParameter(sFHomeVM, "<this>");
        HashMap mapFk0tr = fk0tr();
        Integer numValueOf = Integer.valueOf(sFHomeVM.getFragmentPosition());
        Object obj = mapFk0tr.get(numValueOf);
        if (obj == null) {
            int iWbdsoq = sFHomeVM.getFragmentPosition();
            HashMap map = osx7Pl0E;
            Integer numValueOf2 = Integer.valueOf(sFHomeVM.getFragmentPosition());
            Object n1vNRFSd = map.get(numValueOf2);
            if (n1vNRFSd == null) {
                n1vNRFSd = new Nd.N1vNRFSd(sFHomeVM.getFragmentPosition(), false, 2, null);
                map.put(numValueOf2, n1vNRFSd);
            }
            ItX6BnZf itX6BnZf = new ItX6BnZf(iWbdsoq, ((Nd.N1vNRFSd) n1vNRFSd).getUrl());
            mapFk0tr.put(numValueOf, itX6BnZf);
            obj = itX6BnZf;
        }
        return (ItX6BnZf) obj;
    }

    public final net.one97.paytm.homepage.utils.Lx1jI sgXstV(net.one97.paytm.homepage.repository.LNd998w lNd998w) {
        Intrinsics.checkNotNullParameter(lNd998w, "<this>");
        return ydGaB1bU(lNd998w.dUI84()).rjljd6i();
    }

    public final boolean supclA() {
        return n84TFkA9;
    }

    public final void u4hrVG5i(boolean z10) {
        aXYSYCVY = z10;
    }

    public final void uTIfLNK0() {
        eLbhX59K = true;
        Collection collectionValues = fk0tr().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator it2 = collectionValues.iterator();
        while (it2.hasNext()) {
            ((ItX6BnZf) it2.next()).oZ7qYn();
        }
    }

    public final void uYRSwDm() {
        aXYSYCVY = true;
        Collection collectionValues = fk0tr().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator it2 = collectionValues.iterator();
        while (it2.hasNext()) {
            ((ItX6BnZf) it2.next()).oZ7qYn();
        }
    }

    public final void wZvYQ(final boolean z10, final String caller) {
        Intrinsics.checkNotNullParameter(caller, "caller");
        Task.runOnIOThread(new Runnable() { // from class: net.one97.paytm.homepage.helper.O5Z56VT6
            @Override // java.lang.Runnable
            public final void run() {
                Jg4Z0Io9.oqgjooY(caller, z10);
            }
        });
    }

    public final void yRhi0ouT(String str) {
        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
        Context contextJAM6dcNA = jAM6dcNA();
        Intrinsics.checkNotNullExpressionValue(contextJAM6dcNA, "<get-appContext>(...)");
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(contextJAM6dcNA), str, null, 2, null).gbFHS2(null, new RFQ3AA8());
    }

    public final ItX6BnZf ydGaB1bU(int i10) {
        HashMap mapFk0tr = fk0tr();
        Integer numValueOf = Integer.valueOf(i10);
        Object obj = mapFk0tr.get(numValueOf);
        if (obj == null) {
            HashMap map = osx7Pl0E;
            Integer numValueOf2 = Integer.valueOf(i10);
            Object n1vNRFSd = map.get(numValueOf2);
            if (n1vNRFSd == null) {
                n1vNRFSd = new Nd.N1vNRFSd(i10, false, 2, null);
                map.put(numValueOf2, n1vNRFSd);
            }
            ItX6BnZf itX6BnZf = new ItX6BnZf(i10, ((Nd.N1vNRFSd) n1vNRFSd).getUrl());
            mapFk0tr.put(numValueOf, itX6BnZf);
            obj = itX6BnZf;
        }
        return (ItX6BnZf) obj;
    }

    public final boolean yxejkub(String str) {
        File fileZDWsfFRp;
        try {
            String strOZ7qYn = p740yc.RFQ3AA8.aXYSYCVY().oZ7qYn(SFArtifact.getInstance().getContext(), SFConstants.KEY_NEW_HOME_URL);
            if (strOZ7qYn == null) {
                strOZ7qYn = "https://storefront.paytm.com/v2/h/paytm-homepage";
            }
            String lastPathSegment = Uri.parse(strOZ7qYn).getLastPathSegment();
            if (lastPathSegment == null) {
                lastPathSegment = "";
            }
            dUI84 = new p502qd.N1vNRFSd().mTWLV(true, lastPathSegment, str);
            oZ7qYn = new p502qd.N1vNRFSd().mTWLV(false, lastPathSegment, str);
            String str2 = dUI84;
            File fileZDWsfFRp2 = null;
            if (str2 != null) {
                net.one97.paytm.homepage.utils.N1vNRFSd n1vNRFSd = net.one97.paytm.homepage.utils.N1vNRFSd.eszJ2B0a;
                Context contextJAM6dcNA = eszJ2B0a.jAM6dcNA();
                Intrinsics.checkNotNullExpressionValue(contextJAM6dcNA, "<get-appContext>(...)");
                fileZDWsfFRp = net.one97.paytm.homepage.utils.N1vNRFSd.zDWsfFRp(n1vNRFSd, contextJAM6dcNA, null, str2, 2, null);
            } else {
                fileZDWsfFRp = null;
            }
            String str3 = oZ7qYn;
            if (str3 != null) {
                net.one97.paytm.homepage.utils.N1vNRFSd n1vNRFSd2 = net.one97.paytm.homepage.utils.N1vNRFSd.eszJ2B0a;
                Context contextJAM6dcNA2 = eszJ2B0a.jAM6dcNA();
                Intrinsics.checkNotNullExpressionValue(contextJAM6dcNA2, "<get-appContext>(...)");
                fileZDWsfFRp2 = net.one97.paytm.homepage.utils.N1vNRFSd.zDWsfFRp(n1vNRFSd2, contextJAM6dcNA2, null, str3, 2, null);
            }
            return fileZDWsfFRp != null && fileZDWsfFRp.exists() && fileZDWsfFRp2 != null && fileZDWsfFRp2.exists();
        } catch (Exception unused) {
        }
    }

    public final yc.AAnYcst.MY3jR z3luKc() {
        return ivfTYNl;
    }

    public final void zgyCN88q(final boolean z10, final String str) {
        AsyncTask.THREAD_POOL_EXECUTOR.execute(new Runnable() { // from class: net.one97.paytm.homepage.helper.JmXmcSi
            @Override // java.lang.Runnable
            public final void run() {
                Jg4Z0Io9.ax4dV(str, z10);
            }
        });
    }

    public final boolean zlPyDfl() {
        return eLbhX59K;
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\u0004J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\u0004¨\u0006\u000f"}, d2 = {"Lnet/one97/paytm/homepage/helper/Jg4Z0Io9$MY3jR;", "LLd/MY3jR;", "LLd/RFQ3AA8;", "<init>", "()V", "", "onHomeSettle", "onTabSelected", "", "url", "onDeeplink", "(Ljava/lang/String;)V", "getStorefrontUIType", "()Ljava/lang/String;", "onTabReSelected", "home_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class MY3jR extends Ld.MY3jR implements Ld.RFQ3AA8 {
        @Override // net.one97.paytm.common.entity.home.ITabFragment
        public String getStorefrontUIType() {
            return "v1";
        }

        @Override // net.one97.paytm.common.entity.home.ITabFragment
        public void onDeeplink(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
        }

        @Override // net.one97.paytm.common.entity.home.ITabFragment
        public void onHomeSettle() {
        }

        @Override // net.one97.paytm.common.entity.home.ITabFragment
        public void onTabReSelected() {
        }

        @Override // net.one97.paytm.common.entity.home.ITabFragment
        public void onTabSelected() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class RFQ3AA8 implements B7.RFQ3AA8 {
        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
        }
    }

    public final void kOOHmYh(String str, String str2) {
    }
}
