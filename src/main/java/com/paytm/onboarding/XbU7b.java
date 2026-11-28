package com.paytm.onboarding;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.paytm.onboarding.helper.Bv3FS;
import com.paytm.onboarding.helper.GU39Hcg;
import com.paytm.onboarding.helper.Gyx10a;
import com.paytm.onboarding.helper.Lx1jI;
import com.paytm.onboarding.helper.NUIvmoc;
import com.paytm.onboarding.helper.U080F;
import com.paytm.onboarding.helper.VVpVRy;
import com.paytm.onboarding.helper.W7Cnq5;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.BiConsumer;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.random.RandomKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import kotlinx.coroutines.flow.HicDZW;
import kotlinx.coroutines.flow.JQAVH;
import net.one97.storefront.client.SFCacheDataType;
import net.one97.storefront.client.SFVerticalCacheData;
import net.one97.storefront.modal.sfcommon.OnBoardingAction;
import net.one97.storefront.modal.sfcommon.OnBoardingAid;
import net.one97.storefront.modal.sfcommon.OnBoardingProperty;
import net.one97.storefront.modal.sfcommon.OnboardingExperiments;
import net.one97.storefront.modal.sfcommon.Page;
import net.one97.storefront.modal.sfcommon.Properties;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.SFCacheUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.view.viewmodel.HomeResponse;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.IJQvNt;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XbU7b {
    public static final MY3jR nyeBEo = new MY3jR(null);
    public static XbU7b wtGiK9b;
    public IDClkQ0 aXYSYCVY;
    public String bsO5Vo;
    public String c1pvtY;
    public final String dUI84;
    public String eImdmIyv;
    public final String eLbhX59K;
    public final com.paytm.onboarding.MY3jR eTQUrp;
    public String eszJ2B0a;
    public p252i6.LNd998w ivfTYNl;
    public boolean jAM6dcNA;
    public Map mK94T;
    public OnBoardingProperty mTWLV;
    public boolean n84TFkA9;
    public com.paytm.onboarding.AAnYcst oZ7qYn;
    public final String osx7Pl0E;
    public boolean oyaOvpOs;
    public boolean q1ORKN;
    public boolean qLLw0g;
    public boolean rJCQt16;
    public OnboardingExperiments rjljd6i;
    public boolean rtsRj;
    public boolean sMxPLer;
    public boolean uTIfLNK0;
    public NUIvmoc uYRSwDm;
    public Integer yxejkub;
    public Context zDWsfFRp;
    public List zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[com.paytm.onboarding.helper.MY3jR.values().length];
            try {
                iArr[com.paytm.onboarding.helper.MY3jR.Start.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[com.paytm.onboarding.helper.MY3jR.StepComplete.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[com.paytm.onboarding.helper.MY3jR.Finish.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        int label;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return XbU7b.this.new LNd998w(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            XbU7b.this.q1ORKN(-1, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final XbU7b eszJ2B0a() {
            if (XbU7b.wtGiK9b == null) {
                synchronized (Reflection.getOrCreateKotlinClass(XbU7b.class)) {
                    try {
                        if (XbU7b.wtGiK9b == null) {
                            XbU7b.wtGiK9b = new XbU7b(null);
                            XbU7b xbU7b = XbU7b.wtGiK9b;
                            if (xbU7b != null) {
                                xbU7b.aXYSYCVY = new p252i6.RFQ3AA8().eLbhX59K();
                            }
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            XbU7b xbU7b2 = XbU7b.wtGiK9b;
            Intrinsics.checkNotNull(xbU7b2);
            return xbU7b2;
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public /* synthetic */ class N1vNRFSd extends FunctionReferenceImpl implements Function1 {
        public N1vNRFSd(Object obj) {
            super(1, obj, com.paytm.onboarding.MY3jR.class, "invokeDeeplink", "invokeDeeplink(Ljava/lang/String;)Ljava/lang/Boolean;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(String str) {
            return ((com.paytm.onboarding.MY3jR) this.receiver).eszJ2B0a(str);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ Ref.ObjectRef<String> $url;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements JQAVH {
            public final /* synthetic */ XbU7b njNibPNp;

            public MY3jR(XbU7b xbU7b) {
                this.njNibPNp = xbU7b;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(VVpVRy vVpVRy, Continuation continuation) {
                vVpVRy.aXYSYCVY();
                XbU7b xbU7b = this.njNibPNp;
                xbU7b.fk0tr(vVpVRy, xbU7b.oyaOvpOs());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Context context, Ref.ObjectRef<String> objectRef, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$url = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return XbU7b.this.new RFQ3AA8(this.$context, this.$url, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                if (XbU7b.this.zDWsfFRp != null && !p497q7.LNd998w.iQPti(this.$context)) {
                    HashMap map = new HashMap();
                    map.put("user_id", XbU7b.this.jAM6dcNA());
                    String str = this.$url.element;
                    if (str != null && str.length() != 0) {
                        Lx1jI lx1jIZ3luKc = XbU7b.this.z3luKc();
                        Context context = XbU7b.this.zDWsfFRp;
                        if (context == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mContext");
                            context = null;
                        }
                        HicDZW hicDZWEszJ2B0a = lx1jIZ3luKc.eszJ2B0a(context, this.$url.element, map);
                        MY3jR mY3jR = new MY3jR(XbU7b.this);
                        this.label = 1;
                        if (hicDZWEszJ2B0a.collect(mY3jR, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.onboarding.XbU7b$XbU7b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public /* synthetic */ class C1180XbU7b extends FunctionReferenceImpl implements Function1 {
        public C1180XbU7b(Object obj) {
            super(1, obj, XbU7b.class, "eventCallback", "eventCallback(Lcom/paytm/onboarding/helper/EventType;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((com.paytm.onboarding.helper.MY3jR) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(com.paytm.onboarding.helper.MY3jR p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            ((XbU7b) this.receiver).mTWLV(p10);
        }
    }

    public /* synthetic */ XbU7b(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static final void qLLw0g(Function2 function2, Object obj, Object obj2) {
        function2.invoke(obj, obj2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0022, code lost:
    
        if (r2.equals("paytmmp://home") == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002b, code lost:
    
        if (r2.equals("paytmmp://homepage_primary") == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0036, code lost:
    
        return java.lang.Boolean.valueOf(r1.eTQUrp());
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Boolean yxejkub(com.paytm.onboarding.XbU7b r1, java.lang.String r2) {
        /*
            if (r2 == 0) goto L49
            int r0 = r2.hashCode()
            switch(r0) {
                case -113455244: goto L37;
                case 55012679: goto L25;
                case 827743349: goto L1c;
                case 979354526: goto La;
                default: goto L9;
            }
        L9:
            goto L49
        La:
            java.lang.String r0 = "paytmmp://linkupi"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L13
            goto L49
        L13:
            boolean r1 = r1.nyeBEo()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            return r1
        L1c:
            java.lang.String r0 = "paytmmp://home"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L2e
            goto L49
        L25:
            java.lang.String r0 = "paytmmp://homepage_primary"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L2e
            goto L49
        L2e:
            boolean r1 = r1.eTQUrp()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            return r1
        L37:
            java.lang.String r0 = "paytmmp://dokyc"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L40
            goto L49
        L40:
            boolean r1 = r1.wtGiK9b()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            return r1
        L49:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            boolean r1 = r1.mK94T(r2)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.onboarding.XbU7b.yxejkub(com.paytm.onboarding.XbU7b, java.lang.String):java.lang.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit zPJpxWz(Ref.ObjectRef objectRef, String key, OnBoardingAction action) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(action, "action");
        ((JSONObject) objectRef.element).put(key, action.getAid());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r10v1, types: [T, java.lang.String] */
    public final void bsO5Vo(Context context, String appVersion, String initialUrl, p252i6.LNd998w communicator) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(initialUrl, "initialUrl");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        this.zDWsfFRp = context;
        this.eszJ2B0a = appVersion;
        this.ivfTYNl = communicator;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = SFUtils.validateAndModifyUrlForHttp3$default(SFUtils.INSTANCE, initialUrl, null, null, null, 14, null);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.eszJ2B0a()), null, null, new RFQ3AA8(context, objectRef, null), 3, null);
    }

    public final boolean c1pvtY() {
        String string;
        String str = this.c1pvtY;
        if (str == null || (string = StringsKt.trim((CharSequence) str).toString()) == null) {
            return false;
        }
        p252i6.LNd998w lNd998w = this.ivfTYNl;
        String stringFromGTM = "";
        if (lNd998w != null) {
            if (lNd998w == null) {
                Intrinsics.throwUninitializedPropertyAccessException("jarvisCommunicator");
                lNd998w = null;
            }
            stringFromGTM = lNd998w.getStringFromGTM("app_review_nos", "");
        }
        if (IJQvNt.aXYSYCVY(stringFromGTM)) {
            return false;
        }
        Intrinsics.checkNotNull(stringFromGTM);
        List listSplit$default = StringsKt.split$default((CharSequence) StringsKt.removeSuffix(StringsKt.removePrefix(stringFromGTM, (CharSequence) "["), (CharSequence) "]"), new String[]{","}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it2 = listSplit$default.iterator();
        while (it2.hasNext()) {
            arrayList.add(StringsKt.trim((CharSequence) it2.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return CollectionsKt.toHashSet(arrayList2).contains(string);
    }

    public final IDClkQ0 ceTXybVl() {
        try {
            return new p252i6.RFQ3AA8().eLbhX59K();
        } catch (Exception unused) {
            return null;
        }
    }

    public final void d3penA(Map map) {
        Intrinsics.checkNotNullParameter(map, "map");
        this.mK94T = map;
    }

    public final boolean eImdmIyv(int i10) {
        return Bv3FS.Companion.eszJ2B0a(i10);
    }

    public final boolean eTQUrp() throws JSONException {
        Bundle bundle = new Bundle();
        bundle.putString("display_screen", this.eImdmIyv);
        rjljd6i(bundle);
        p252i6.LNd998w lNd998w = this.ivfTYNl;
        if (lNd998w == null) {
            Intrinsics.throwUninitializedPropertyAccessException("jarvisCommunicator");
            lNd998w = null;
        }
        lNd998w.eszJ2B0a("paytmmp://homepage_primary", bundle);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.eLbhX59K()), null, null, new LNd998w(null), 3, null);
        IDClkQ0 iDClkQ0 = this.aXYSYCVY;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        return true;
    }

    public Gyx10a egsKh() {
        return W7Cnq5.eszJ2B0a.dUI84();
    }

    public final void fk0tr(VVpVRy it2, Integer num) {
        List<Page> page;
        Properties properties;
        List<OnboardingExperiments> arrayList;
        List<OnboardingExperiments> arrayList2;
        OnBoardingProperty onBoardingProperty;
        OnBoardingProperty onBoardingProperty2;
        Intrinsics.checkNotNullParameter(it2, "it");
        if (it2.aXYSYCVY()) {
            this.mTWLV = new OnBoardingProperty();
            HomeResponse homeResponseEszJ2B0a = it2.eszJ2B0a();
            if (homeResponseEszJ2B0a == null || (page = homeResponseEszJ2B0a.getPage()) == null) {
                return;
            }
            Iterator<Page> it3 = page.iterator();
            while (it3.hasNext()) {
                for (View view : it3.next().getViews()) {
                    if (view.getType().equals(ViewHolderFactory.LAYOUT_SMART_ICON_GROUP_GRID_4XN) && (properties = view.getProperties()) != null) {
                        Map<String, OnBoardingAid> actionsUniverse = properties.getActionsUniverse();
                        if (actionsUniverse != null && (onBoardingProperty2 = this.mTWLV) != null) {
                            onBoardingProperty2.setActionsUniverse(actionsUniverse);
                        }
                        Map<String, String> userStates = properties.getUserStates();
                        if (userStates != null && (onBoardingProperty = this.mTWLV) != null) {
                            onBoardingProperty.setUserStates(userStates);
                        }
                        List<OnboardingExperiments> experiments = properties.getExperiments();
                        if (experiments != null) {
                            OnBoardingProperty onBoardingProperty3 = this.mTWLV;
                            if (onBoardingProperty3 != null) {
                                if (onBoardingProperty3 == null || (arrayList2 = onBoardingProperty3.getExperiments()) == null) {
                                    arrayList2 = new ArrayList<>();
                                }
                                onBoardingProperty3.setExperiments(arrayList2);
                            }
                            OnBoardingProperty onBoardingProperty4 = this.mTWLV;
                            List<OnboardingExperiments> experiments2 = onBoardingProperty4 != null ? onBoardingProperty4.getExperiments() : null;
                            Intrinsics.checkNotNull(experiments2, "null cannot be cast to non-null type java.util.ArrayList<net.one97.storefront.modal.sfcommon.OnboardingExperiments>");
                            ((ArrayList) experiments2).addAll(experiments);
                        }
                        List<OnboardingExperiments> experiments3 = properties.getExperiments();
                        if (experiments3 != null) {
                            OnBoardingProperty onBoardingProperty5 = this.mTWLV;
                            if (onBoardingProperty5 != null) {
                                if (onBoardingProperty5 == null || (arrayList = onBoardingProperty5.getExperiments()) == null) {
                                    arrayList = new ArrayList<>();
                                }
                                onBoardingProperty5.setExperiments(arrayList);
                            }
                            OnBoardingProperty onBoardingProperty6 = this.mTWLV;
                            List<OnboardingExperiments> experiments4 = onBoardingProperty6 != null ? onBoardingProperty6.getExperiments() : null;
                            ArrayList arrayList3 = experiments4 instanceof ArrayList ? (ArrayList) experiments4 : null;
                            if (arrayList3 != null) {
                                arrayList3.addAll(experiments3);
                            }
                        }
                        Object config = properties.getConfig();
                        if (config != null && (config instanceof Map) && new JSONObject((Map) config).optBoolean("lap_toggle")) {
                            this.n84TFkA9 = true;
                        }
                    }
                }
            }
        }
    }

    public final boolean gA0EO() {
        OnBoardingProperty onBoardingProperty;
        List<OnboardingExperiments> experiments;
        Map<String, String> userStates;
        if (this.rjljd6i != null || this.yxejkub == null) {
            return false;
        }
        OnBoardingProperty onBoardingProperty2 = this.mTWLV;
        String str = (onBoardingProperty2 == null || (userStates = onBoardingProperty2.getUserStates()) == null) ? null : userStates.get(String.valueOf(this.yxejkub));
        if (str != null && (onBoardingProperty = this.mTWLV) != null && (experiments = onBoardingProperty.getExperiments()) != null) {
            for (OnboardingExperiments onboardingExperiments : experiments) {
                if (onboardingExperiments.getExpId().equals(str)) {
                    this.rjljd6i = onboardingExperiments;
                    break;
                }
            }
        }
        OnboardingExperiments onboardingExperiments2 = this.rjljd6i;
        if (onboardingExperiments2 == null) {
            return false;
        }
        onboardingExperiments2.getExpId();
        onboardingExperiments2.getExpName();
        Map<String, OnBoardingAction> actions = onboardingExperiments2.getActions();
        OnBoardingProperty onBoardingProperty3 = this.mTWLV;
        com.paytm.onboarding.AAnYcst aAnYcst = new com.paytm.onboarding.AAnYcst(actions, onBoardingProperty3 != null ? onBoardingProperty3.getActionsUniverse() : null, onboardingExperiments2.getStartKey(), new N1vNRFSd(uYRSwDm()), new C1180XbU7b(this));
        this.oZ7qYn = aAnYcst;
        aAnYcst.eszJ2B0a();
        return true;
    }

    public final String jAM6dcNA() {
        return String.valueOf(RangesKt.random(new IntRange(0, 99), RandomKt.Random(System.currentTimeMillis())));
    }

    public final void jdF33N(int i10, int i11, Intent intent) {
        Bundle extras;
        if (intent != null && (extras = intent.getExtras()) != null) {
            Set<String> setKeySet = extras.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
            Iterator<T> it2 = setKeySet.iterator();
            while (it2.hasNext()) {
                Objects.toString(extras.get((String) it2.next()));
            }
        }
        q1ORKN(i11, intent);
    }

    public final boolean mK94T(String deeplink) {
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        if (deeplink.length() != 0 && StringsKt.endsWith$default(deeplink, "isDeviceBinded=", false, 2, (Object) null)) {
            deeplink = deeplink + this.oyaOvpOs;
        }
        p252i6.LNd998w lNd998w = this.ivfTYNl;
        if (lNd998w == null) {
            Intrinsics.throwUninitializedPropertyAccessException("jarvisCommunicator");
            lNd998w = null;
        }
        return i6.LNd998w.MY3jR.eszJ2B0a(lNd998w, deeplink, null, 2, null);
    }

    public final void mTWLV(com.paytm.onboarding.helper.MY3jR type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Objects.toString(type);
        GU39Hcg gU39HcgIvfTYNl = W7Cnq5.eszJ2B0a.ivfTYNl();
        int i10 = AAnYcst.eszJ2B0a[type.ordinal()];
        if (i10 == 1) {
            Integer num = this.yxejkub;
            boolean z10 = this.uTIfLNK0;
            boolean z11 = this.qLLw0g;
            boolean z12 = this.q1ORKN;
            boolean zRtsRj = rtsRj();
            boolean z13 = this.rtsRj;
            NUIvmoc nUIvmoc = this.uYRSwDm;
            OnboardingExperiments onboardingExperiments = this.rjljd6i;
            com.paytm.onboarding.AAnYcst aAnYcst = this.oZ7qYn;
            Map map = this.mK94T;
            String str = this.eszJ2B0a;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAppVersion");
                str = null;
            }
            gU39HcgIvfTYNl.ivfTYNl(num, z10, z11, z12, zRtsRj, z13, nUIvmoc, onboardingExperiments, aAnYcst, map, str);
            return;
        }
        if (i10 == 2) {
            Integer num2 = this.yxejkub;
            boolean z14 = this.uTIfLNK0;
            boolean z15 = this.qLLw0g;
            boolean z16 = this.q1ORKN;
            boolean zRtsRj2 = rtsRj();
            boolean z17 = this.rtsRj;
            NUIvmoc nUIvmoc2 = this.uYRSwDm;
            OnboardingExperiments onboardingExperiments2 = this.rjljd6i;
            com.paytm.onboarding.AAnYcst aAnYcst2 = this.oZ7qYn;
            String str2 = this.eszJ2B0a;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAppVersion");
                str2 = null;
            }
            gU39HcgIvfTYNl.osx7Pl0E(num2, z14, z15, z16, zRtsRj2, z17, nUIvmoc2, onboardingExperiments2, aAnYcst2, str2);
            return;
        }
        if (i10 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        Integer num3 = this.yxejkub;
        boolean z18 = this.uTIfLNK0;
        boolean z19 = this.qLLw0g;
        boolean z20 = this.q1ORKN;
        boolean zRtsRj3 = rtsRj();
        boolean z21 = this.rtsRj;
        NUIvmoc nUIvmoc3 = this.uYRSwDm;
        OnboardingExperiments onboardingExperiments3 = this.rjljd6i;
        com.paytm.onboarding.AAnYcst aAnYcst3 = this.oZ7qYn;
        String str3 = this.eszJ2B0a;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAppVersion");
            str3 = null;
        }
        gU39HcgIvfTYNl.dUI84(num3, z18, z19, z20, zRtsRj3, z21, nUIvmoc3, onboardingExperiments3, aAnYcst3, str3);
    }

    public Integer n84TFkA9(int i10, com.paytm.onboarding.helper.RFQ3AA8 key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Map mapZDWsfFRp = W7Cnq5.eszJ2B0a.zDWsfFRp();
        if (c1pvtY()) {
            return 101;
        }
        if (this.rJCQt16) {
            if (i10 != -1) {
                return Integer.valueOf(i10);
            }
            if (key.zDWsfFRp() && key.aXYSYCVY() == NUIvmoc.Organic) {
                return 1;
            }
            if (key.zDWsfFRp() && key.aXYSYCVY() == NUIvmoc.NonOrganic) {
                return 10;
            }
            return (Integer) mapZDWsfFRp.get(key);
        }
        if (this.sMxPLer && IJQvNt.aXYSYCVY(this.bsO5Vo)) {
            return 19;
        }
        if (!StringsKt.equals("DORMANT", this.bsO5Vo, true)) {
            return null;
        }
        if (i10 != -1) {
            return Integer.valueOf(i10);
        }
        if (key.zDWsfFRp() && key.aXYSYCVY() == NUIvmoc.Organic) {
            return 1;
        }
        if (key.zDWsfFRp() && key.aXYSYCVY() == NUIvmoc.NonOrganic) {
            return 10;
        }
        return (Integer) mapZDWsfFRp.get(key);
    }

    public final boolean nyeBEo() {
        boolean zIqeJCB = p261ig.LNd998w.bsO5Vo().iqeJCB();
        if (this.qLLw0g) {
            zIqeJCB = p261ig.LNd998w.bsO5Vo().yRR2N();
        }
        Gyx10a gyx10aEgsKh = egsKh();
        Context context = this.zDWsfFRp;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context = null;
        }
        boolean zEszJ2B0a = Gyx10a.MY3jR.eszJ2B0a(gyx10aEgsKh, context, "is-upi-user", false, false, 8, null);
        if (!zIqeJCB) {
            return false;
        }
        if (!this.n84TFkA9 || !this.rJCQt16 || this.rtsRj) {
            if (zEszJ2B0a) {
                return false;
            }
            Context context2 = this.zDWsfFRp;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
                context2 = null;
            }
            Objects.toString(context2);
            p252i6.LNd998w lNd998w = this.ivfTYNl;
            if (lNd998w != null) {
                if (lNd998w == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("jarvisCommunicator");
                    lNd998w = null;
                }
                i6.LNd998w.MY3jR.eszJ2B0a(lNd998w, "paytmmp://upi_onboarding?source=auth&action=onboarding", null, 2, null);
                this.eImdmIyv = "/upi_benefits_page_onboarding_new";
            }
            return true;
        }
        Context context3 = this.zDWsfFRp;
        if (context3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context3 = null;
        }
        Objects.toString(context3);
        p252i6.LNd998w lNd998w2 = this.ivfTYNl;
        if (lNd998w2 != null) {
            if (lNd998w2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("jarvisCommunicator");
                lNd998w2 = null;
            }
            i6.LNd998w.MY3jR.eszJ2B0a(lNd998w2, "paytmmp://upi?featuretype=linkBank&source=auth&action=onboarding&isDeviceBinded=" + this.oyaOvpOs, null, 2, null);
        }
        return true;
    }

    public final Integer oyaOvpOs() {
        return this.yxejkub;
    }

    public final void q1ORKN(int i10, Intent intent) {
        String string;
        Bundle extras;
        U080F u080f = U080F.SUCCESS;
        if (i10 == -1) {
            if (intent == null || (extras = intent.getExtras()) == null || (string = extras.getString("result")) == null) {
                string = "";
            }
            if (CollectionsKt.listOf((Object[]) new String[]{"back", "skip"}).contains(string)) {
                u080f = U080F.SKIPPED;
            } else {
                String lowerCase = string.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "fail", false, 2, (Object) null)) {
                    u080f = U080F.FAILURE;
                }
            }
        } else if (i10 == 0) {
            u080f = U080F.FAILURE;
        }
        uTIfLNK0(u080f);
    }

    public final com.paytm.onboarding.helper.RFQ3AA8 rJCQt16(Map map, int i10) {
        Object key;
        Intrinsics.checkNotNullParameter(map, "map");
        for (Map.Entry entry : map.entrySet()) {
            if (((Number) entry.getValue()).intValue() == i10) {
                key = entry.getKey();
                return (com.paytm.onboarding.helper.RFQ3AA8) key;
            }
        }
        key = null;
        return (com.paytm.onboarding.helper.RFQ3AA8) key;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [T, org.json.JSONObject] */
    public final void rjljd6i(Bundle bundle) throws JSONException {
        List listDUI84;
        List<com.paytm.onboarding.helper.AAnYcst> listDUI85;
        String expId;
        OnboardingExperiments onboardingExperiments = this.rjljd6i;
        int i10 = 0;
        boolean zEquals = (onboardingExperiments == null || (expId = onboardingExperiments.getExpId()) == null) ? false : expId.equals("exp4");
        if (this.qLLw0g && zEquals) {
            JSONObject jSONObject = new JSONObject();
            OnboardingExperiments onboardingExperiments2 = this.rjljd6i;
            if (onboardingExperiments2 != null) {
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = new JSONObject();
                Map<String, OnBoardingAction> actions = onboardingExperiments2.getActions();
                if (actions != null) {
                    final Function2 function2 = new Function2() { // from class: com.paytm.onboarding.LNd998w
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return XbU7b.zPJpxWz(objectRef, (String) obj, (OnBoardingAction) obj2);
                        }
                    };
                    actions.forEach(new BiConsumer() { // from class: com.paytm.onboarding.N1vNRFSd
                        @Override // java.util.function.BiConsumer
                        public final void accept(Object obj, Object obj2) {
                            XbU7b.qLLw0g(function2, obj, obj2);
                        }
                    });
                }
                jSONObject.put("actions", ((JSONObject) objectRef.element).toString());
                Map<String, OnBoardingAction> actions2 = onboardingExperiments2.getActions();
                jSONObject.put("size", actions2 != null ? Integer.valueOf(actions2.size()) : null);
                jSONObject.put("expId", onboardingExperiments2.getExpId());
            }
            com.paytm.onboarding.AAnYcst aAnYcst = this.oZ7qYn;
            if (aAnYcst != null && (listDUI85 = aAnYcst.dUI84()) != null) {
                for (com.paytm.onboarding.helper.AAnYcst aAnYcst2 : listDUI85) {
                    jSONObject.put("result-" + i10, aAnYcst2.eszJ2B0a() + "," + aAnYcst2.aXYSYCVY() + "," + aAnYcst2.zDWsfFRp() + "," + aAnYcst2.eLbhX59K());
                    i10++;
                }
            }
            com.paytm.onboarding.AAnYcst aAnYcst3 = this.oZ7qYn;
            if (aAnYcst3 != null && (listDUI84 = aAnYcst3.dUI84()) != null) {
                jSONObject.put("resultsize", listDUI84.size());
            }
            bundle.putString("exp4_data", jSONObject.toString());
        }
    }

    public final boolean rtsRj() {
        boolean z10 = this.rJCQt16;
        if (z10 || this.jAM6dcNA) {
            return !z10 || this.rtsRj;
        }
        return false;
    }

    public final void sMxPLer(int i10, boolean z10, boolean z11, boolean z12, boolean z13, String str) {
        Context context;
        IDClkQ0 iDClkQ0;
        com.paytm.onboarding.helper.RFQ3AA8 rfq3aa8RJCQt16;
        String string;
        String str2 = "";
        try {
            this.c1pvtY = str;
            Gyx10a gyx10aEgsKh = egsKh();
            Context context2 = this.zDWsfFRp;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
                context2 = null;
            }
            this.qLLw0g = Gyx10a.MY3jR.eszJ2B0a(gyx10aEgsKh, context2, SFMiYa.IS_FROM_SIGNUP, false, false, 8, null);
            this.q1ORKN = true;
            this.rJCQt16 = z10;
            Gyx10a gyx10aEgsKh2 = egsKh();
            Context context3 = this.zDWsfFRp;
            if (context3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
                context = null;
            } else {
                context = context3;
            }
            this.uTIfLNK0 = Gyx10a.MY3jR.eszJ2B0a(gyx10aEgsKh2, context, SFMiYa.USERINFO_MIN_KYC, false, false, 8, null);
            NUIvmoc.MY3jR mY3jR = NUIvmoc.Companion;
            Gyx10a gyx10aEgsKh3 = egsKh();
            Context context4 = this.zDWsfFRp;
            if (context4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
                context4 = null;
            }
            this.uYRSwDm = mY3jR.eszJ2B0a(gyx10aEgsKh3.eszJ2B0a(context4, "af_status", "", false));
            this.jAM6dcNA = z11;
            this.rtsRj = z12;
            this.oyaOvpOs = z13;
            Gyx10a gyx10aEgsKh4 = egsKh();
            Context context5 = this.zDWsfFRp;
            if (context5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
                context5 = null;
            }
            this.bsO5Vo = gyx10aEgsKh4.eszJ2B0a(context5, "upi_profile_status", "", false);
            Gyx10a gyx10aEgsKh5 = egsKh();
            Context context6 = this.zDWsfFRp;
            if (context6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
                context6 = null;
            }
            this.sMxPLer = gyx10aEgsKh5.aXYSYCVY(context6, "is_upi_profile_status_null", true, false);
            Map mapZDWsfFRp = W7Cnq5.eszJ2B0a.zDWsfFRp();
            this.yxejkub = n84TFkA9(i10, new com.paytm.onboarding.helper.RFQ3AA8(this.uYRSwDm, this.qLLw0g, this.q1ORKN, rtsRj(), this.uTIfLNK0));
            SFCacheUtils.Companion companion = SFCacheUtils.INSTANCE;
            Integer num = this.yxejkub;
            if (num != null && (string = num.toString()) != null) {
                str2 = string;
            }
            companion.updateVerticalData(new SFVerticalCacheData(SFConstants.KEY_OB_USER_STATE, new SFCacheDataType.StringTypeSF(str2), true), false);
            NUIvmoc nUIvmoc = this.uYRSwDm;
            rtsRj();
            Objects.toString(nUIvmoc);
            if (i10 != -1 && (rfq3aa8RJCQt16 = rJCQt16(mapZDWsfFRp, i10)) != null) {
                this.qLLw0g = rfq3aa8RJCQt16.zDWsfFRp();
                this.q1ORKN = rfq3aa8RJCQt16.eszJ2B0a();
                this.rJCQt16 = rfq3aa8RJCQt16.ivfTYNl();
                this.uTIfLNK0 = rfq3aa8RJCQt16.eLbhX59K();
            }
            this.rjljd6i = null;
            IDClkQ0 iDClkQ1 = this.aXYSYCVY;
            if (iDClkQ1 == null || ((iDClkQ1 != null && iDClkQ1.isCancelled()) || ((iDClkQ0 = this.aXYSYCVY) != null && iDClkQ0.yxejkub()))) {
                this.aXYSYCVY = ceTXybVl();
            }
            if (gA0EO()) {
                return;
            }
            uYRSwDm().eszJ2B0a("paytmmp://homepage_primary");
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
            uYRSwDm().eszJ2B0a("paytmmp://homepage_primary");
        }
    }

    public final void uTIfLNK0(U080F status) {
        Intrinsics.checkNotNullParameter(status, "status");
        com.paytm.onboarding.AAnYcst aAnYcst = this.oZ7qYn;
        if (aAnYcst != null) {
            aAnYcst.aXYSYCVY(status);
        }
    }

    public com.paytm.onboarding.MY3jR uYRSwDm() {
        return this.eTQUrp;
    }

    public final boolean wtGiK9b() {
        p252i6.LNd998w lNd998w;
        if (!(this.qLLw0g ? p261ig.LNd998w.bsO5Vo().g6RGH0() : p261ig.LNd998w.bsO5Vo().wzitIAJ8()) || this.uTIfLNK0 || (lNd998w = this.ivfTYNl) == null) {
            return false;
        }
        if (lNd998w == null) {
            Intrinsics.throwUninitializedPropertyAccessException("jarvisCommunicator");
            lNd998w = null;
        }
        boolean zEszJ2B0a = i6.LNd998w.MY3jR.eszJ2B0a(lNd998w, "paytmmp://min_kyc?featuretype=onboarding", null, 2, null);
        this.eImdmIyv = "/kyc/detail_screen";
        return zEszJ2B0a;
    }

    public Lx1jI z3luKc() {
        return W7Cnq5.eszJ2B0a.osx7Pl0E();
    }

    public XbU7b() {
        this.eLbhX59K = "OnBoarding-Module";
        this.osx7Pl0E = "onboarding";
        this.dUI84 = "result";
        this.zPJpxWz = new ArrayList();
        this.uYRSwDm = NUIvmoc.Organic;
        this.sMxPLer = true;
        this.eImdmIyv = "";
        this.eTQUrp = new com.paytm.onboarding.MY3jR() { // from class: com.paytm.onboarding.RFQ3AA8
            @Override // com.paytm.onboarding.MY3jR
            public final Boolean eszJ2B0a(String str) {
                return XbU7b.yxejkub(this.eszJ2B0a, str);
            }
        };
    }
}
