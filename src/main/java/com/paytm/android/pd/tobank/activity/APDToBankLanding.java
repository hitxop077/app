package com.paytm.android.pd.tobank.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.result.ActivityResult;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.RkdvoZ;
import androidx.compose.runtime.SvaBAkIt;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.layout.UvR31Td;
import androidx.compose.ui.platform.CuakH3s9;
import androidx.compose.ui.platform.KPH7ZX6;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.D4KLUvX;
import androidx.lifecycle.IMpOqqn;
import androidx.lifecycle.YcaGN;
import com.paytm.android.pd.base.activities.APDBaseComposeActivity;
import com.paytm.android.pd.common.activities.APDSearchSheet;
import com.paytm.android.pd.tobank.states.ComposeList;
import com.paytm.android.pd.tobank.ui.IDClkQ0;
import com.paytm.android.pd.tobank.viewmodel.VPDToBankLanding;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.walletnew.provider.AddMoneyDeepLinkConstant;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Objects;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.flow.Qq2TyU2J;
import net.one97.paytm.common.entity.chat.content.model.MPCChatChannel;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.common.entity.pd.MPDSearchConfig;
import net.one97.paytm.scanner.models.QrScanSessionLogger;
import net.one97.storefront.client.menusheet.model.SFMenuModel;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u0000 M2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0001NB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u0006J#\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u000f2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J1\u0010\u0019\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\tH\u0003¢\u0006\u0004\b\u001b\u0010\u0006J\u0013\u0010\u001d\u001a\u00020\t*\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001cH\u0002¢\u0006\u0004\b \u0010\u001eJ\u0019\u0010#\u001a\u00020\t2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0014¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\tH\u0014¢\u0006\u0004\b%\u0010\u0006J\u000f\u0010&\u001a\u00020\tH\u0015¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\t2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\tH\u0014¢\u0006\u0004\b,\u0010\u0006J\u000f\u0010-\u001a\u00020\tH\u0014¢\u0006\u0004\b-\u0010\u0006J\u000f\u0010.\u001a\u00020\tH\u0016¢\u0006\u0004\b.\u0010\u0006R\u001b\u00103\u001a\u00020\u00028TX\u0094\u0084\u0002¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0016\u00106\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00107\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u00105R\u0016\u00109\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00105R\u0016\u0010;\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00105R\u0016\u0010?\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010C\u001a\u00020@8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u0010BR\u001e\u0010H\u001a\n\u0012\u0004\u0012\u00020E\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010L\u001a\u00020I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010K¨\u0006P²\u0006\f\u0010O\u001a\u00020\u00038\nX\u008a\u0084\u0002"}, d2 = {"Lcom/paytm/android/pd/tobank/activity/APDToBankLanding;", "Lcom/paytm/android/pd/base/activities/APDBaseComposeActivity;", "Lcom/paytm/android/pd/tobank/viewmodel/VPDToBankLanding;", "Lcom/paytm/android/pd/tobank/states/MY3jR;", "Lcom/paytm/android/pd/tomobilenew/fragments/LNd998w$AAnYcst;", "<init>", "()V", "Ld4/AAnYcst;", TooltipItemAddressModel.TYPE_ITEM, "", "nQhc4EwB", "(Ld4/AAnYcst;)V", "jbJcSKo", "LG3/LNd998w;", "eventAction", "", "eventValue", "d2pAT", "(LG3/LNd998w;Ljava/lang/String;)V", "eventActionString", "label", "jMJwZ", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "eventLabels", "kZTVc", "(LG3/LNd998w;Ljava/lang/String;[Ljava/lang/String;)V", "gYrer6", "Landroid/widget/PopupWindow;", "jLPNJQ", "(Landroid/widget/PopupWindow;)V", "popupWindow", "x1WJE9FH", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "fdmP9GD", "(Landroidx/compose/runtime/SFMiYa;I)V", "Lnet/one97/paytm/common/entity/chat/content/model/MPCChatChannel;", "chatChannel", "fhuc3", "(Lnet/one97/paytm/common/entity/chat/content/model/MPCChatChannel;)V", "init", "inject", "onBackPressed", "zYD7SXW6", "Lkotlin/Lazy;", "dJso1", "()Lcom/paytm/android/pd/tobank/viewmodel/VPDToBankLanding;", "viewModel", "xINpNt2d", "Ljava/lang/String;", p497q7.SFMiYa.INSURANCE_VARIENT, "screenName", "vskcqLTQ", "source", "pz7TsV", "tabName", "", "dNE3s", "I", "optionCounter", "Landroid/view/View;", "i2VlO", "Landroid/view/View;", SFConstants.VIEW, "Lby9d0b1/AAnYcst;", "Landroid/content/Intent;", "zigsCJW", "Lby9d0b1/AAnYcst;", "launchForSetPinResult", "", "ca3iT", "Z", "isSelfTransferCardPresent", "bBHqyf", "MY3jR", "state", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class APDToBankLanding extends APDBaseComposeActivity<VPDToBankLanding, com.paytm.android.pd.tobank.states.MY3jR> implements com.paytm.android.pd.tomobilenew.fragments.LNd998w.AAnYcst {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int xnFvJEz = 8;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public boolean isSelfTransferCardPresent;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public int optionCounter;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public String screenName;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public View view;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public String variant;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public by9d0b1.AAnYcst launchForSetPinResult;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final Lazy viewModel = new D4KLUvX(Reflection.getOrCreateKotlinClass(VPDToBankLanding.class), new A3.RFQ3AA8(this), new A3.LNd998w(this), null, 8, null);

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public String source = "";

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public String tabName = "";

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[p098d4.RFQ3AA8.values().length];
            try {
                iArr[p098d4.RFQ3AA8.EMBED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p098d4.RFQ3AA8.METHOD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p098d4.RFQ3AA8.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        int label;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return APDToBankLanding.this.new LNd998w(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                VPDToBankLanding vPDToBankLandingDJso1 = APDToBankLanding.this.dJso1();
                this.label = 1;
                obj = vPDToBankLandingDJso1.rJf1uA1G(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                APDToBankLanding.this.getWindow().getDecorView().setLayerType(1, null);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.android.pd.tobank.activity.APDToBankLanding$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a(Context context, String variant, String source) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(variant, "variant");
            Intrinsics.checkNotNullParameter(source, "source");
            Intent intent = new Intent(context, (Class<?>) APDToBankLanding.class);
            intent.putExtra(p497q7.SFMiYa.INSURANCE_VARIENT, variant);
            intent.putExtra("source", source);
            p761z4.MY3jR.eszJ2B0a(intent, context);
            context.startActivity(intent);
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        int label;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return APDToBankLanding.this.new N1vNRFSd(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                VPDToBankLanding vPDToBankLandingDJso1 = APDToBankLanding.this.dJso1();
                APDToBankLanding aPDToBankLanding = APDToBankLanding.this;
                int iDUI84 = ((com.paytm.android.pd.tobank.states.MY3jR) aPDToBankLanding.dJso1().pRC4y()).dUI84();
                this.label = 1;
                if (vPDToBankLandingDJso1.mnnFu(aPDToBankLanding, iDUI84, this) == coroutine_suspended) {
                    return coroutine_suspended;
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
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ APDToBankLanding this$0;

            /* JADX INFO: renamed from: com.paytm.android.pd.tobank.activity.APDToBankLanding$RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1099MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ APDToBankLanding njNibPNp;

                public C1099MY3jR(APDToBankLanding aPDToBankLanding) {
                    this.njNibPNp = aPDToBankLanding;
                }

                @Override // kotlinx.coroutines.flow.JQAVH
                /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                public final Object emit(VPDToBankLanding.XbU7b xbU7b, Continuation continuation) {
                    if (xbU7b instanceof VPDToBankLanding.XbU7b.GU39Hcg) {
                        VPDToBankLanding.XbU7b.GU39Hcg gU39Hcg = (VPDToBankLanding.XbU7b.GU39Hcg) xbU7b;
                        APDToBankLanding.v8p4FNN(this.njNibPNp, G3.LNd998w.TO_BANK_PIN_LIMIT_REACHED, null, new String[]{"", "", "", gU39Hcg.eszJ2B0a(), gU39Hcg.aXYSYCVY()}, 2, null);
                        this.njNibPNp.gYrer6();
                    } else if (xbU7b instanceof VPDToBankLanding.XbU7b.LNd998w) {
                        VPDToBankLanding.XbU7b.LNd998w lNd998w = (VPDToBankLanding.XbU7b.LNd998w) xbU7b;
                        APDToBankLanding.v8p4FNN(this.njNibPNp, lNd998w.eszJ2B0a(), null, lNd998w.aXYSYCVY(), 2, null);
                    } else if (xbU7b instanceof VPDToBankLanding.XbU7b.JQAVH) {
                        VPDToBankLanding.XbU7b.JQAVH jqavh = (VPDToBankLanding.XbU7b.JQAVH) xbU7b;
                        APDToBankLanding.v8p4FNN(this.njNibPNp, jqavh.eszJ2B0a(), null, new String[]{jqavh.aXYSYCVY(), jqavh.eLbhX59K()}, 2, null);
                    } else {
                        if (xbU7b instanceof VPDToBankLanding.XbU7b.RFQ3AA8) {
                            this.njNibPNp.isSelfTransferCardPresent = true;
                            Object objMnnFu = this.njNibPNp.dJso1().mnnFu(this.njNibPNp, ((VPDToBankLanding.XbU7b.RFQ3AA8) xbU7b).eszJ2B0a(), continuation);
                            return objMnnFu == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMnnFu : Unit.INSTANCE;
                        }
                        if (xbU7b instanceof VPDToBankLanding.XbU7b.AAnYcst) {
                            by9d0b1.AAnYcst aAnYcst = this.njNibPNp.launchForSetPinResult;
                            if (aAnYcst != null) {
                                APDToBankLanding aPDToBankLanding = this.njNibPNp;
                                aPDToBankLanding.dJso1().nMgzJAb(aPDToBankLanding, ((VPDToBankLanding.XbU7b.AAnYcst) xbU7b).eszJ2B0a(), aAnYcst);
                            }
                        } else if (xbU7b instanceof VPDToBankLanding.XbU7b.N1vNRFSd) {
                            VPDToBankLanding vPDToBankLandingDJso1 = this.njNibPNp.dJso1();
                            APDToBankLanding aPDToBankLanding2 = this.njNibPNp;
                            FragmentManager supportFragmentManager = aPDToBankLanding2.getSupportFragmentManager();
                            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                            VPDToBankLanding.XbU7b.N1vNRFSd n1vNRFSd = (VPDToBankLanding.XbU7b.N1vNRFSd) xbU7b;
                            vPDToBankLandingDJso1.yFlnvGrD(aPDToBankLanding2, supportFragmentManager, n1vNRFSd.aXYSYCVY(), n1vNRFSd.eszJ2B0a());
                        } else if (xbU7b instanceof VPDToBankLanding.XbU7b.HicDZW) {
                            Toast.makeText(this.njNibPNp, ((VPDToBankLanding.XbU7b.HicDZW) xbU7b).eszJ2B0a(), 1).show();
                        } else if (Intrinsics.areEqual(xbU7b, VPDToBankLanding.XbU7b.W7Cnq5.eszJ2B0a)) {
                            this.njNibPNp.ldrPnFf5().showSessionTimeOutAlert(this.njNibPNp, null, null, new NetworkCustomError(), false, true);
                        } else if (xbU7b instanceof VPDToBankLanding.XbU7b.C1107XbU7b) {
                            VPDToBankLanding.XbU7b.C1107XbU7b c1107XbU7b = (VPDToBankLanding.XbU7b.C1107XbU7b) xbU7b;
                            APDToBankLanding.v8p4FNN(this.njNibPNp, G3.LNd998w.TO_BANK_MT_P2P_TO_SELF_ACCOUNT_LOADED, null, new String[]{String.valueOf(c1107XbU7b.eszJ2B0a()), c1107XbU7b.aXYSYCVY() ? "1" : "0", "", "p2p::self"}, 2, null);
                        } else {
                            if (!(xbU7b instanceof VPDToBankLanding.XbU7b.MY3jR)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            VPDToBankLanding.XbU7b.MY3jR mY3jR = (VPDToBankLanding.XbU7b.MY3jR) xbU7b;
                            APDToBankLanding.v8p4FNN(this.njNibPNp, G3.LNd998w.TO_BANK_BALANCE_SHOWN, null, new String[]{mY3jR.eszJ2B0a(), String.valueOf(mY3jR.aXYSYCVY())}, 2, null);
                        }
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(APDToBankLanding aPDToBankLanding, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = aPDToBankLanding;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Qq2TyU2J qq2TyU2JAhxwvx7 = this.this$0.dJso1().getNet.one97.storefront.utils.GAUtil.EVENT java.lang.String();
                    C1099MY3jR c1099MY3jR = new C1099MY3jR(this.this$0);
                    this.label = 1;
                    if (qq2TyU2JAhxwvx7.collect(c1099MY3jR, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                throw new KotlinNothingValueException();
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return APDToBankLanding.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                APDToBankLanding aPDToBankLanding = APDToBankLanding.this;
                androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst = androidx.lifecycle.VI3TfJlk.AAnYcst.STARTED;
                MY3jR mY3jR = new MY3jR(aPDToBankLanding, null);
                this.label = 1;
                if (YcaGN.aXYSYCVY(aPDToBankLanding, aAnYcst, mY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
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

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements F3.RFQ3AA8.AAnYcst {
            public final /* synthetic */ APDToBankLanding eszJ2B0a;

            public MY3jR(APDToBankLanding aPDToBankLanding) {
                this.eszJ2B0a = aPDToBankLanding;
            }

            @Override // F3.RFQ3AA8.AAnYcst
            public void aXYSYCVY(G3.LNd998w eventAction, String str) {
                Intrinsics.checkNotNullParameter(eventAction, "eventAction");
                Objects.toString(eventAction);
                this.eszJ2B0a.d2pAT(eventAction, str);
            }

            @Override // F3.RFQ3AA8.AAnYcst
            public void eszJ2B0a(String deeplink) {
                Intrinsics.checkNotNullParameter(deeplink, "deeplink");
                this.eszJ2B0a.ldrPnFf5().osx7Pl0E(this.eszJ2B0a, deeplink);
            }
        }

        public W7Cnq5(Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return APDToBankLanding.this.new W7Cnq5(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            SFMenuModel sFMenuModelEszJ2B0a;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            APDToBankLanding.uvpAZ(APDToBankLanding.this, G3.LNd998w.TO_BANK_MENU_OPEN_BUTTON_CLICKED, null, 2, null);
            p158f4.MY3jR mY3jROsx7Pl0E = ((com.paytm.android.pd.tobank.states.MY3jR) APDToBankLanding.this.dJso1().pRC4y()).osx7Pl0E();
            if (mY3jROsx7Pl0E == null || (sFMenuModelEszJ2B0a = mY3jROsx7Pl0E.eszJ2B0a()) == null) {
                return Unit.INSTANCE;
            }
            N3.MY3jR mY3jR = N3.MY3jR.eszJ2B0a;
            APDToBankLanding aPDToBankLanding = APDToBankLanding.this;
            mY3jR.aXYSYCVY(aPDToBankLanding, sFMenuModelEszJ2B0a, new MY3jR(aPDToBankLanding));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        int label;

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return APDToBankLanding.this.new XbU7b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                VPDToBankLanding vPDToBankLandingDJso1 = APDToBankLanding.this.dJso1();
                APDToBankLanding aPDToBankLanding = APDToBankLanding.this;
                int iDUI84 = ((com.paytm.android.pd.tobank.states.MY3jR) aPDToBankLanding.dJso1().pRC4y()).dUI84();
                this.label = 1;
                if (vPDToBankLandingDJso1.mnnFu(aPDToBankLanding, iDUI84, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            APDToBankLanding.this.dJso1().c8t6q(false);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final com.paytm.android.pd.tobank.states.MY3jR dUMDR3(QwG7ExJ qwG7ExJ) {
        return (com.paytm.android.pd.tobank.states.MY3jR) qwG7ExJ.getValue();
    }

    public static final View e6J7pX(APDToBankLanding aPDToBankLanding, Context it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        View view = new View(it2);
        aPDToBankLanding.view = view;
        return view;
    }

    public static final Unit fUgw8K(APDToBankLanding aPDToBankLanding, p098d4.AAnYcst item) {
        Intrinsics.checkNotNullParameter(item, "item");
        aPDToBankLanding.nQhc4EwB(item);
        return Unit.INSTANCE;
    }

    public static final Unit fuOP47Cb(APDToBankLanding aPDToBankLanding, int i10) {
        aPDToBankLanding.ldrPnFf5().osx7Pl0E(aPDToBankLanding, "paytmmp://upi?featuretype=bank_account_linking&srcVal=toBank&source=toBank");
        v8p4FNN(aPDToBankLanding, G3.LNd998w.TO_BANK_ADD_ACCOUNT_CLICKED, null, new String[]{String.valueOf(i10)}, 2, null);
        return Unit.INSTANCE;
    }

    public static final Unit j22Ow9vN(APDToBankLanding aPDToBankLanding, int i10, boolean z10) {
        v8p4FNN(aPDToBankLanding, G3.LNd998w.TO_BANK_VIEW_BANK_ACCOUNTS_CLICKED, null, new String[]{String.valueOf(i10), z10 ? "view_less" : SFConstants.VIEW_MORE}, 2, null);
        return Unit.INSTANCE;
    }

    private final void jLPNJQ(PopupWindow popupWindow) {
        View rootView = popupWindow.getContentView().getRootView();
        Object systemService = popupWindow.getContentView().getContext().getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        WindowManager windowManager = (WindowManager) systemService;
        ViewGroup.LayoutParams layoutParams = rootView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
        WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
        layoutParams2.flags |= 2;
        layoutParams2.dimAmount = popupWindow.isShowing() ? 0.8f : 0.0f;
        windowManager.updateViewLayout(rootView, layoutParams2);
    }

    public static final Unit lMYBjm1Z(APDToBankLanding aPDToBankLanding, int i10, p158f4.RFQ3AA8 tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        aPDToBankLanding.dJso1().roOlr(tab);
        xcLzV(aPDToBankLanding, G3.LNd998w.TO_BANK_RECENT_TAB_CHANGED.getValue(), tab.zDWsfFRp(), null, 4, null);
        return Unit.INSTANCE;
    }

    public static final Unit pJRO5(APDToBankLanding aPDToBankLanding, int i10, p158f4.AAnYcst data) {
        Intrinsics.checkNotNullParameter(data, "data");
        by9d0b1.AAnYcst aAnYcst = aPDToBankLanding.launchForSetPinResult;
        if (aAnYcst != null) {
            aPDToBankLanding.dJso1().nMgzJAb(aPDToBankLanding, data, aAnYcst);
            uvpAZ(aPDToBankLanding, G3.LNd998w.TO_BANK_SET_UPI_PIN, null, 2, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit pLwVUFgf(APDToBankLanding aPDToBankLanding) {
        aPDToBankLanding.jbJcSKo();
        return Unit.INSTANCE;
    }

    public static final void pShAnnp(APDToBankLanding aPDToBankLanding, PopupWindow popupWindow, View view) {
        aPDToBankLanding.x1WJE9FH(popupWindow);
    }

    public static final boolean pnM8H(APDToBankLanding aPDToBankLanding, PopupWindow popupWindow, View view, MotionEvent motionEvent) {
        aPDToBankLanding.x1WJE9FH(popupWindow);
        return true;
    }

    public static final Unit rIHX3(APDToBankLanding aPDToBankLanding, KPH7ZX6 kph7zx6, boolean z10, int i10, p098d4.AAnYcst item) {
        p158f4.RFQ3AA8 rfq3aa8;
        String str;
        String strZDWsfFRp;
        String strZDWsfFRp2;
        Object next;
        Intrinsics.checkNotNullParameter(item, "item");
        G3.LNd998w lNd998w = z10 ? G3.LNd998w.TO_BANK_SEARCH_BENEFICIARY_ITEM_CLICKED : G3.LNd998w.TO_BANK_BENEFICIARY_ITEM_CLICKED;
        ComposeList composeListIvfTYNl = ((com.paytm.android.pd.tobank.states.MY3jR) aPDToBankLanding.dJso1().pRC4y()).ivfTYNl();
        if (composeListIvfTYNl != null) {
            Iterator<T> it2 = composeListIvfTYNl.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!((p158f4.RFQ3AA8) next).osx7Pl0E());
            rfq3aa8 = (p158f4.RFQ3AA8) next;
        } else {
            rfq3aa8 = null;
        }
        if (kph7zx6 != null) {
            kph7zx6.hide();
        }
        G3.MY3jR mY3jRNimiGA = aPDToBankLanding.nimiGA();
        String str2 = aPDToBankLanding.source;
        String value = lNd998w.getValue();
        String str3 = aPDToBankLanding.screenName;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenName");
            str = null;
        } else {
            str = str3;
        }
        int i11 = aPDToBankLanding.optionCounter + 1;
        aPDToBankLanding.optionCounter = i11;
        String[] strArr = {String.valueOf(i11)};
        String strValueOf = String.valueOf(i10 + 1);
        if (item.eLbhX59K().isPinned) {
            strZDWsfFRp = item.zDWsfFRp() + "_pinned";
        } else {
            strZDWsfFRp = item.zDWsfFRp();
        }
        if (z10) {
            strZDWsfFRp2 = "recents_search";
        } else if (rfq3aa8 == null || (strZDWsfFRp2 = rfq3aa8.zDWsfFRp()) == null) {
            strZDWsfFRp2 = "N/A";
        }
        mY3jRNimiGA.aXYSYCVY(str2, value, str, new String[]{strValueOf, "", "", strZDWsfFRp, strZDWsfFRp2}, strArr);
        if (item.yxejkub()) {
            String str4 = item.eszJ2B0a() ? "1" : "0";
            G3.MY3jR mY3jRNimiGA2 = aPDToBankLanding.nimiGA();
            String str5 = aPDToBankLanding.source;
            G3.LNd998w lNd998w2 = G3.LNd998w.TO_MOBILE_INWARD_TXN_RECENT_CLICK;
            String str6 = aPDToBankLanding.screenName;
            if (str6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenName");
                str6 = null;
            }
            G3.MY3jR.eLbhX59K(mY3jRNimiGA2, str5, lNd998w2, str6, new String[]{QrScanSessionLogger.ACTION_RECENTS, str4}, null, 16, null);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("event_category", aPDToBankLanding.source);
        linkedHashMap.put("event_label4", item.zDWsfFRp());
        linkedHashMap.put("event_label5", z10 ? "recents_searchbar" : p497q7.SFMiYa.PREF_RECENTS);
        O3.RFQ3AA8 rfq3aa8LdrPnFf5 = aPDToBankLanding.ldrPnFf5();
        CJRCommonNetworkCall.VerticalId verticalId = CJRCommonNetworkCall.VerticalId.PAYTM_DISCOVERY;
        O3.RFQ3AA8.MY3jR.eszJ2B0a(rfq3aa8LdrPnFf5, aPDToBankLanding, verticalId, item.eLbhX59K(), item.zPJpxWz(), new MPCChatSourceTracker(aPDToBankLanding.dJso1().mtvoSHYx(), verticalId, linkedHashMap, null, 8, null), false, false, false, 224, null);
        return Unit.INSTANCE;
    }

    public static final Unit rVVCuD(APDToBankLanding aPDToBankLanding) {
        aPDToBankLanding.onBackPressed();
        return Unit.INSTANCE;
    }

    public static final Unit rpQQ1bZ(APDToBankLanding aPDToBankLanding, p158f4.AAnYcst data, int i10) {
        Intrinsics.checkNotNullParameter(data, "data");
        aPDToBankLanding.ldrPnFf5().rE2D9ww(aPDToBankLanding, data, new MPCChatSourceTracker("Discovery", CJRCommonNetworkCall.VerticalId.PAYTM_DISCOVERY, MapsKt.mapOf(TuplesKt.to("event_category", aPDToBankLanding.source), TuplesKt.to("event_label4", "bank_ac"), TuplesKt.to("event_label5", "to_self_section")), null, 8, null));
        v8p4FNN(aPDToBankLanding, G3.LNd998w.TO_BANK_BANK_CLICKED, null, new String[]{data.zDWsfFRp(), String.valueOf(i10)}, 2, null);
        return Unit.INSTANCE;
    }

    public static final void sKXAQ1t(APDToBankLanding aPDToBankLanding, ActivityResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.getNet.one97.paytm.nativesdk.Constants.SDKConstants.GA_KEY_RESULT_CODE java.lang.String() == -1) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(aPDToBankLanding), null, null, aPDToBankLanding.new N1vNRFSd(null), 3, null);
        }
    }

    public static final Unit t6vEnjR(APDToBankLanding aPDToBankLanding, int i10, p158f4.AAnYcst data) {
        Intrinsics.checkNotNullParameter(data, "data");
        VPDToBankLanding vPDToBankLandingDJso1 = aPDToBankLanding.dJso1();
        FragmentManager supportFragmentManager = aPDToBankLanding.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        vPDToBankLandingDJso1.yFlnvGrD(aPDToBankLanding, supportFragmentManager, i10, data);
        String strELbhX59K = data.eLbhX59K();
        if (strELbhX59K != null) {
            v8p4FNN(aPDToBankLanding, G3.LNd998w.TO_BANK_CHECK_BALANCE_CLICKED, null, new String[]{strELbhX59K, String.valueOf(i10)}, 2, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit utI2b6(APDToBankLanding aPDToBankLanding) {
        G3.LNd998w lNd998w = G3.LNd998w.TO_BANK_RECENT_SEARCH_CLICKED;
        int i10 = aPDToBankLanding.optionCounter + 1;
        aPDToBankLanding.optionCounter = i10;
        aPDToBankLanding.d2pAT(lNd998w, String.valueOf(i10));
        String str = aPDToBankLanding.screenName;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenName");
            str = null;
        }
        APDSearchSheet.INSTANCE.eszJ2B0a(aPDToBankLanding, new MPDSearchConfig(str, aPDToBankLanding.source, CollectionsKt.toHashSet(aPDToBankLanding.dJso1().j7Fl83()), true, ((com.paytm.android.pd.tobank.states.MY3jR) aPDToBankLanding.dJso1().pRC4y()).q1ORKN(), false, false, null, null, null, false, false, new MPCChatSourceTracker(Intrinsics.areEqual(aPDToBankLanding.dJso1().getQ7.SFMiYa.INSURANCE_VARIENT java.lang.String(), "toUpi") ? "mt_toUPIAppsSearch" : "mt_toBankSearch", CJRCommonNetworkCall.VerticalId.PAYTM_DISCOVERY, MapsKt.mapOf(TuplesKt.to("event_category", aPDToBankLanding.source)), null, 8, null), aPDToBankLanding.source, "", aPDToBankLanding.getString(p760z3.VI3TfJlk.pd_tobank_recent_text_1), 2016, null), false, false);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void uvpAZ(APDToBankLanding aPDToBankLanding, G3.LNd998w lNd998w, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        aPDToBankLanding.d2pAT(lNd998w, str);
    }

    public static /* synthetic */ void v8p4FNN(APDToBankLanding aPDToBankLanding, G3.LNd998w lNd998w, String str, String[] strArr, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        aPDToBankLanding.kZTVc(lNd998w, str, strArr);
    }

    public static final Unit vuQglJb(APDToBankLanding aPDToBankLanding, int i10, p098d4.LNd998w widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        if (widget.eLbhX59K() != null) {
            String strELbhX59K = widget.eLbhX59K();
            String strValueOf = String.valueOf(i10 + 1);
            int i11 = aPDToBankLanding.optionCounter + 1;
            aPDToBankLanding.optionCounter = i11;
            aPDToBankLanding.jMJwZ(strELbhX59K, strValueOf, String.valueOf(i11));
        }
        int i12 = AAnYcst.eszJ2B0a[widget.oZ7qYn().ordinal()];
        if (i12 == 1) {
            aPDToBankLanding.ldrPnFf5().osx7Pl0E(aPDToBankLanding, widget.aXYSYCVY());
        } else if (i12 == 2) {
            widget.ivfTYNl();
        } else if (i12 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }

    private final void x1WJE9FH(PopupWindow popupWindow) {
        popupWindow.dismiss();
    }

    public static /* synthetic */ void xcLzV(APDToBankLanding aPDToBankLanding, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "";
        }
        if ((i10 & 4) != 0) {
            str3 = null;
        }
        aPDToBankLanding.jMJwZ(str, str2, str3);
    }

    public final void d2pAT(G3.LNd998w eventAction, String eventValue) {
        xcLzV(this, eventAction.getValue(), null, eventValue, 2, null);
    }

    public VPDToBankLanding dJso1() {
        return (VPDToBankLanding) this.viewModel.getValue();
    }

    @Override // com.paytm.android.pd.base.activities.APDBaseComposeActivity
    public void fdmP9GD(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        sFMiYa.rJCQt16(-1245754405);
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(-1245754405, i10, -1, "com.paytm.android.pd.tobank.activity.APDToBankLanding.Compose (APDToBankLanding.kt:117)");
        }
        Function1 function1 = null;
        QwG7ExJ qwG7ExJAXYSYCVY = SvaBAkIt.aXYSYCVY(dJso1().getState(), null, sFMiYa, 0, 1);
        final KPH7ZX6 kph7zx6 = (KPH7ZX6) sFMiYa.gA0EO(CuakH3s9.mTWLV());
        androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
        androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(Wg91SLQ.osx7Pl0E(mY3jR, 0.0f, 1, null), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.surface4, sFMiYa, 0), null, 2, null);
        UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
        int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
        RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
        androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhZDWsfFRp);
        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
        Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
        if (sFMiYa.eTQUrp() == null) {
            androidx.compose.runtime.Lx1jI.eLbhX59K();
        }
        sFMiYa.rjljd6i();
        if (sFMiYa.eImdmIyv()) {
            sFMiYa.rrOpSI(function0EszJ2B0a);
        } else {
            sFMiYa.ivfTYNl();
        }
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa);
        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR2.ivfTYNl());
        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
        Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
        if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
        }
        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
        androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
        androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = Wg91SLQ.osx7Pl0E(mY3jR, 0.0f, 1, null);
        sFMiYa.rJCQt16(-377425799);
        boolean zANB31q = sFMiYa.aNB31q(this);
        Object objSgXstV = sFMiYa.sgXstV();
        if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = new Function1() { // from class: com.paytm.android.pd.tobank.activity.JQAVH
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return APDToBankLanding.e6J7pX(this.njNibPNp, (Context) obj);
                }
            };
            sFMiYa.z3luKc(objSgXstV);
        }
        sFMiYa.uYRSwDm();
        androidx.compose.ui.viewinterop.LNd998w.eszJ2B0a((Function1) objSgXstV, jqavhOsx7Pl0E2, null, sFMiYa, 48, 4);
        com.paytm.android.pd.tobank.states.MY3jR mY3jRDUMDR3 = dUMDR3(qwG7ExJAXYSYCVY);
        sFMiYa.rJCQt16(-377414733);
        if (dUMDR3(qwG7ExJAXYSYCVY).jAM6dcNA()) {
            sFMiYa.rJCQt16(-377413189);
            boolean zANB31q2 = sFMiYa.aNB31q(this);
            Object objSgXstV2 = sFMiYa.sgXstV();
            if (zANB31q2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV2 = new Function1() { // from class: com.paytm.android.pd.tobank.activity.SFMiYa
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return APDToBankLanding.fUgw8K(this.njNibPNp, (p098d4.AAnYcst) obj);
                    }
                };
                sFMiYa.z3luKc(objSgXstV2);
            }
            function1 = (Function1) objSgXstV2;
            sFMiYa.uYRSwDm();
        }
        Function1 function2 = function1;
        sFMiYa.uYRSwDm();
        sFMiYa.rJCQt16(-377407966);
        boolean zANB31q3 = sFMiYa.aNB31q(this);
        Object objSgXstV3 = sFMiYa.sgXstV();
        if (zANB31q3 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV3 = new Function2() { // from class: com.paytm.android.pd.tobank.activity.U080F
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return APDToBankLanding.vuQglJb(this.njNibPNp, ((Integer) obj).intValue(), (p098d4.LNd998w) obj2);
                }
            };
            sFMiYa.z3luKc(objSgXstV3);
        }
        Function2 function3 = (Function2) objSgXstV3;
        sFMiYa.uYRSwDm();
        sFMiYa.rJCQt16(-377384812);
        boolean zANB31q4 = sFMiYa.aNB31q(this);
        Object objSgXstV4 = sFMiYa.sgXstV();
        if (zANB31q4 || objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV4 = new Function0() { // from class: com.paytm.android.pd.tobank.activity.VI3TfJlk
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return APDToBankLanding.utI2b6(this.njNibPNp);
                }
            };
            sFMiYa.z3luKc(objSgXstV4);
        }
        Function0 function0 = (Function0) objSgXstV4;
        sFMiYa.uYRSwDm();
        sFMiYa.rJCQt16(-377321647);
        boolean zANB31q5 = sFMiYa.aNB31q(this) | sFMiYa.mTWLV(kph7zx6);
        Object objSgXstV5 = sFMiYa.sgXstV();
        if (zANB31q5 || objSgXstV5 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV5 = new Function3() { // from class: com.paytm.android.pd.tobank.activity.AAnYcst
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return APDToBankLanding.rIHX3(this.njNibPNp, kph7zx6, ((Boolean) obj).booleanValue(), ((Integer) obj2).intValue(), (p098d4.AAnYcst) obj3);
                }
            };
            sFMiYa.z3luKc(objSgXstV5);
        }
        Function3 function4 = (Function3) objSgXstV5;
        sFMiYa.uYRSwDm();
        sFMiYa.rJCQt16(-377245234);
        boolean zANB31q6 = sFMiYa.aNB31q(this);
        Object objSgXstV6 = sFMiYa.sgXstV();
        if (zANB31q6 || objSgXstV6 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV6 = new Function0() { // from class: com.paytm.android.pd.tobank.activity.RFQ3AA8
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return APDToBankLanding.rVVCuD(this.njNibPNp);
                }
            };
            sFMiYa.z3luKc(objSgXstV6);
        }
        Function0 function5 = (Function0) objSgXstV6;
        sFMiYa.uYRSwDm();
        sFMiYa.rJCQt16(-377242450);
        boolean zANB31q7 = sFMiYa.aNB31q(this);
        Object objSgXstV7 = sFMiYa.sgXstV();
        if (zANB31q7 || objSgXstV7 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV7 = new Function0() { // from class: com.paytm.android.pd.tobank.activity.LNd998w
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return APDToBankLanding.pLwVUFgf(this.njNibPNp);
                }
            };
            sFMiYa.z3luKc(objSgXstV7);
        }
        Function0 function6 = (Function0) objSgXstV7;
        sFMiYa.uYRSwDm();
        sFMiYa.rJCQt16(-377239483);
        boolean zANB31q8 = sFMiYa.aNB31q(this);
        Object objSgXstV8 = sFMiYa.sgXstV();
        if (zANB31q8 || objSgXstV8 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV8 = new Function2() { // from class: com.paytm.android.pd.tobank.activity.N1vNRFSd
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return APDToBankLanding.lMYBjm1Z(this.njNibPNp, ((Integer) obj).intValue(), (p158f4.RFQ3AA8) obj2);
                }
            };
            sFMiYa.z3luKc(objSgXstV8);
        }
        Function2 function7 = (Function2) objSgXstV8;
        sFMiYa.uYRSwDm();
        sFMiYa.rJCQt16(-377232653);
        boolean zANB31q9 = sFMiYa.aNB31q(this);
        Object objSgXstV9 = sFMiYa.sgXstV();
        if (zANB31q9 || objSgXstV9 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV9 = new Function2() { // from class: com.paytm.android.pd.tobank.activity.XbU7b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return APDToBankLanding.pJRO5(this.njNibPNp, ((Integer) obj).intValue(), (p158f4.AAnYcst) obj2);
                }
            };
            sFMiYa.z3luKc(objSgXstV9);
        }
        Function2 function8 = (Function2) objSgXstV9;
        sFMiYa.uYRSwDm();
        sFMiYa.rJCQt16(-377222001);
        boolean zANB31q10 = sFMiYa.aNB31q(this);
        Object objSgXstV10 = sFMiYa.sgXstV();
        if (zANB31q10 || objSgXstV10 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV10 = new Function2() { // from class: com.paytm.android.pd.tobank.activity.W7Cnq5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return APDToBankLanding.t6vEnjR(this.njNibPNp, ((Integer) obj).intValue(), (p158f4.AAnYcst) obj2);
                }
            };
            sFMiYa.z3luKc(objSgXstV10);
        }
        Function2 function9 = (Function2) objSgXstV10;
        sFMiYa.uYRSwDm();
        sFMiYa.rJCQt16(-377204734);
        boolean zANB31q11 = sFMiYa.aNB31q(this);
        Object objSgXstV11 = sFMiYa.sgXstV();
        if (zANB31q11 || objSgXstV11 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV11 = new Function1() { // from class: com.paytm.android.pd.tobank.activity.Lx1jI
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return APDToBankLanding.fuOP47Cb(this.njNibPNp, ((Integer) obj).intValue());
                }
            };
            sFMiYa.z3luKc(objSgXstV11);
        }
        Function1 function10 = (Function1) objSgXstV11;
        sFMiYa.uYRSwDm();
        sFMiYa.rJCQt16(-377188248);
        boolean zANB31q12 = sFMiYa.aNB31q(this);
        Object objSgXstV12 = sFMiYa.sgXstV();
        if (zANB31q12 || objSgXstV12 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV12 = new Function2() { // from class: com.paytm.android.pd.tobank.activity.Bv3FS
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return APDToBankLanding.rpQQ1bZ(this.njNibPNp, (p158f4.AAnYcst) obj, ((Integer) obj2).intValue());
                }
            };
            sFMiYa.z3luKc(objSgXstV12);
        }
        Function2 function11 = (Function2) objSgXstV12;
        sFMiYa.uYRSwDm();
        sFMiYa.rJCQt16(-377157329);
        boolean zANB31q13 = sFMiYa.aNB31q(this);
        Object objSgXstV13 = sFMiYa.sgXstV();
        if (zANB31q13 || objSgXstV13 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV13 = new Function2() { // from class: com.paytm.android.pd.tobank.activity.VVpVRy
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return APDToBankLanding.j22Ow9vN(this.njNibPNp, ((Integer) obj).intValue(), ((Boolean) obj2).booleanValue());
                }
            };
            sFMiYa.z3luKc(objSgXstV13);
        }
        sFMiYa.uYRSwDm();
        IDClkQ0.osx7Pl0E(mY3jRDUMDR3, function3, function0, function4, function2, function5, function6, function7, function8, function9, function10, function11, (Function2) objSgXstV13, sFMiYa, 0, 0);
        sFMiYa.dUI84();
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
    }

    @Override // com.paytm.android.pd.tomobilenew.fragments.LNd998w.AAnYcst
    public void fhuc3(MPCChatChannel chatChannel) {
        Intrinsics.checkNotNullParameter(chatChannel, "chatChannel");
        dJso1().pOWyalWZ(chatChannel, this.source, this.tabName);
    }

    public final void gYrer6() {
        Object systemService = getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        View view = null;
        View viewInflate = ((LayoutInflater) systemService).inflate(p760z3.VVpVRy.mte_dialog_pin_error, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        TextView textView = (TextView) viewInflate.findViewById(p760z3.Bv3FS.tvDescPinError);
        if (textView != null) {
            textView.setText(getString(p760z3.VI3TfJlk.pd_error_text_fav_recents, String.valueOf(dJso1().nuVNgEgU())));
        }
        final PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1, true);
        View view2 = this.view;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(SFConstants.VIEW);
        } else {
            view = view2;
        }
        popupWindow.showAtLocation(view, 17, 0, 0);
        viewInflate.setAnimation(AnimationUtils.loadAnimation(this, p760z3.W7Cnq5.wallet_payment_retry_shake));
        View viewFindViewById = viewInflate.findViewById(p760z3.Bv3FS.btnGotIt);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        ((Button) viewFindViewById).setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.pd.tobank.activity.GU39Hcg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                APDToBankLanding.pShAnnp(this.njNibPNp, popupWindow, view3);
            }
        });
        viewInflate.setOnTouchListener(new View.OnTouchListener() { // from class: com.paytm.android.pd.tobank.activity.HicDZW
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view3, MotionEvent motionEvent) {
                return APDToBankLanding.pnM8H(this.njNibPNp, popupWindow, view3, motionEvent);
            }
        });
        jLPNJQ(popupWindow);
    }

    @Override // com.paytm.android.pd.base.activities.APDBaseComposeActivity
    public void init() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), null, null, new RFQ3AA8(null), 3, null);
    }

    @Override // com.paytm.android.pd.base.activities.APDBaseWithVMActivity
    public void inject() {
        p760z3.RFQ3AA8.eszJ2B0a().c1pvtY(this);
        String stringExtra = getIntent().getStringExtra(p497q7.SFMiYa.INSURANCE_VARIENT);
        if (stringExtra == null) {
            stringExtra = AddMoneyDeepLinkConstant.DESTINATION_TO_BANK;
        }
        this.variant = stringExtra;
        VPDToBankLanding vPDToBankLandingDJso1 = dJso1();
        String str = this.variant;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException(p497q7.SFMiYa.INSURANCE_VARIENT);
            str = null;
        }
        vPDToBankLandingDJso1.mam7B(str);
        String str2 = this.variant;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(p497q7.SFMiYa.INSURANCE_VARIENT);
            str2 = null;
        }
        this.screenName = Intrinsics.areEqual(str2, "toUpi") ? "/mt_p2p_to_upi" : "/mt_p2p_to_bank_ac";
        String strOZ7qYn = C3.RFQ3AA8.oZ7qYn(getIntent().getStringExtra("source"));
        if (strOZ7qYn == null) {
            String str3 = this.variant;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(p497q7.SFMiYa.INSURANCE_VARIENT);
                str3 = null;
            }
            strOZ7qYn = Intrinsics.areEqual(str3, AddMoneyDeepLinkConstant.DESTINATION_TO_BANK) ? "to_bank" : "to_upi";
        }
        this.source = strOZ7qYn;
        uvpAZ(this, G3.LNd998w.TO_BANK_AC_PAGE_LOADED, null, 2, null);
    }

    public final void jMJwZ(String eventActionString, String label, String eventValue) {
        String[] strArr = eventValue != null ? new String[]{eventValue} : new String[0];
        G3.MY3jR mY3jRNimiGA = nimiGA();
        String str = this.source;
        String str2 = this.screenName;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenName");
            str2 = null;
        }
        String str3 = str2;
        if (label == null) {
            label = "N/A";
        }
        mY3jRNimiGA.aXYSYCVY(str, eventActionString, str3, new String[]{label}, strArr);
    }

    public final void jbJcSKo() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), null, null, new W7Cnq5(null), 3, null);
    }

    public final void kZTVc(G3.LNd998w eventAction, String eventValue, String[] eventLabels) {
        String[] strArr = eventValue != null ? new String[]{eventValue} : new String[0];
        G3.MY3jR mY3jRNimiGA = nimiGA();
        String str = this.source;
        String str2 = this.screenName;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenName");
            str2 = null;
        }
        mY3jRNimiGA.eszJ2B0a(str, eventAction, str2, eventLabels, strArr);
    }

    public final void nQhc4EwB(p098d4.AAnYcst item) {
        String str;
        r4.Bv3FS.MY3jR mY3jRELbhX59K = r4.Bv3FS.MY3jR.C2213MY3jR.eLbhX59K(r4.Bv3FS.MY3jR.Companion, item, null, 2, null);
        String str2 = this.source;
        String strAXYSYCVY = p524r4.U080F.eszJ2B0a.aXYSYCVY(dJso1().getBankAccountsOnly());
        String str3 = this.screenName;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenName");
            str = null;
        } else {
            str = str3;
        }
        com.paytm.android.pd.tomobilenew.fragments.GU39Hcg.ivfTYNl(this, mY3jRELbhX59K, str2, strAXYSYCVY, str, null, 16, null);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        G3.LNd998w lNd998w = G3.LNd998w.TO_BANK_BACK_ICON_CLICKED;
        int i10 = this.optionCounter + 1;
        this.optionCounter = i10;
        d2pAT(lNd998w, String.valueOf(i10));
        super.onBackPressed();
    }

    @Override // com.paytm.android.pd.base.activities.APDBaseWithVMActivity, com.paytm.android.pd.base.activities.APDBase, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), null, null, new LNd998w(null), 3, null);
        this.launchForSetPinResult = registerForActivityResult(new bvyou.JQAVH(), new by9d0b1.MY3jR() { // from class: com.paytm.android.pd.tobank.activity.MY3jR
            @Override // by9d0b1.MY3jR
            public final void eszJ2B0a(Object obj) {
                APDToBankLanding.sKXAQ1t(this.eszJ2B0a, (ActivityResult) obj);
            }
        });
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.isSelfTransferCardPresent && dJso1().getShouldRefreshBankList()) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), null, null, new XbU7b(null), 3, null);
        }
    }
}
