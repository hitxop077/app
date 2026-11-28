package com.paytm.android.receivemoney;

import I4.JmXmcSi;
import Nc.ECK8f;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.net.Uri;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.activity.result.ActivityResult;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.SvaBAkIt;
import androidx.compose.ui.platform.ComposeView;
import androidx.core.content.FileProvider;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.CuakH3s9;
import androidx.lifecycle.IMpOqqn;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.paytm.android.pd.common.compose.ZKBAd;
import com.paytm.android.pd.tobank.states.ComposeList;
import com.paytm.android.receivemoney.viewholders.composables.qrsection.HUx1xD;
import com.paytm.android.receivemoney.viewmodel.VPDReceiveMoney;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.sprint.sdk.SprintConfig;
import java.io.File;
import java.io.FileOutputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.ItX6BnZf;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.homepage.helper.LE.lqJkkIVotwJU;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.ItemCTA;
import net.one97.storefront.modal.sfcommon.Properties;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.SFCacheUtils;
import ypmo8tp.AliKj1I;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class GU39Hcg implements com.paytm.android.receivemoney.MY3jR, O3.AAnYcst {
    public final ItX6BnZf bBHqyf;
    public by9d0b1.AAnYcst ca3iT;
    public boolean dNE3s;
    public final UjGBKKw fdmP9GD;
    public final H3.MY3jR gmzPK;
    public final VPDReceiveMoney i2VlO;
    public final FragmentActivity njNibPNp;
    public Nc.VI3TfJlk pz7TsV;
    public final O3.RFQ3AA8 vo5p9AUA;
    public final UjGBKKw vskcqLTQ;
    public final com.paytm.android.pd.common.manager.utility.MY3jR xINpNt2d;
    public String xnFvJEz;
    public final K3.MY3jR zYD7SXW6;
    public final Lazy zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ boolean Z$0;
        int label;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke(((Boolean) obj).booleanValue(), (D4.N1vNRFSd) obj2, (Continuation<? super Pair<Boolean, D4.LNd998w>>) obj3);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return TuplesKt.to(Boxing.boxBoolean(this.Z$0), ((D4.N1vNRFSd) this.L$0).getProfileCTAData());
        }

        public final Object invoke(boolean z10, D4.N1vNRFSd n1vNRFSd, Continuation<? super Pair<Boolean, D4.LNd998w>> continuation) {
            AAnYcst aAnYcst = new AAnYcst(continuation);
            aAnYcst.Z$0 = z10;
            aAnYcst.L$0 = n1vNRFSd;
            return aAnYcst.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS extends SuspendLambda implements Function2 {
        final /* synthetic */ FragmentActivity $activityContext;
        final /* synthetic */ boolean $isDarkMode;
        Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ D4.N1vNRFSd $profileData;
            int label;
            final /* synthetic */ GU39Hcg this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(GU39Hcg gU39Hcg, D4.N1vNRFSd n1vNRFSd, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = gU39Hcg;
                this.$profileData = n1vNRFSd;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, this.$profileData, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return this.this$0.gA0EO(this.$profileData.getAvatarUrl());
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Bitmap> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Bv3FS(boolean z10, FragmentActivity fragmentActivity, Continuation<? super Bv3FS> continuation) {
            super(2, continuation);
            this.$isDarkMode = z10;
            this.$activityContext = fragmentActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GU39Hcg.this.new Bv3FS(this.$isDarkMode, this.$activityContext, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x008a, code lost:
        
            if (r1.e13FQ6(r4, r9, r5, r8) == r0) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r8.label
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L24
                if (r1 == r4) goto L1c
                if (r1 != r3) goto L14
                kotlin.ResultKt.throwOnFailure(r9)
                goto L99
            L14:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L1c:
                java.lang.Object r1 = r8.L$0
                D4.XbU7b r1 = (D4.XbU7b) r1
                kotlin.ResultKt.throwOnFailure(r9)
                goto L66
            L24:
                kotlin.ResultKt.throwOnFailure(r9)
                com.paytm.android.receivemoney.GU39Hcg r9 = com.paytm.android.receivemoney.GU39Hcg.this
                com.paytm.android.receivemoney.viewmodel.VPDReceiveMoney r9 = r9.rrOpSI()
                kotlinx.coroutines.flow.CWlPQz9u r9 = r9.getProfileDataStateFlow()
                java.lang.Object r9 = r9.getValue()
                D4.N1vNRFSd r9 = (D4.N1vNRFSd) r9
                com.paytm.android.receivemoney.GU39Hcg r1 = com.paytm.android.receivemoney.GU39Hcg.this
                com.paytm.android.receivemoney.viewmodel.VPDReceiveMoney r1 = r1.rrOpSI()
                kotlinx.coroutines.flow.CWlPQz9u r1 = r1.getQrDataStateFlow()
                java.lang.Object r1 = r1.getValue()
                D4.XbU7b r1 = (D4.XbU7b) r1
                com.paytm.android.receivemoney.GU39Hcg r5 = com.paytm.android.receivemoney.GU39Hcg.this
                com.paytm.android.receivemoney.viewmodel.VPDReceiveMoney r5 = r5.rrOpSI()
                r5.dQccS3()
                kotlinx.coroutines.UjGBKKw r5 = U3.MY3jR.aXYSYCVY()
                com.paytm.android.receivemoney.GU39Hcg$Bv3FS$MY3jR r6 = new com.paytm.android.receivemoney.GU39Hcg$Bv3FS$MY3jR
                com.paytm.android.receivemoney.GU39Hcg r7 = com.paytm.android.receivemoney.GU39Hcg.this
                r6.<init>(r7, r9, r2)
                r8.L$0 = r1
                r8.label = r4
                java.lang.Object r9 = kotlinx.coroutines.HicDZW.dUI84(r5, r6, r8)
                if (r9 != r0) goto L66
                goto L8c
            L66:
                android.graphics.Bitmap r9 = (android.graphics.Bitmap) r9
                com.paytm.android.receivemoney.GU39Hcg r4 = com.paytm.android.receivemoney.GU39Hcg.this
                android.graphics.Bitmap r5 = r1.mTWLV()
                boolean r1 = r1.eImdmIyv()
                boolean r6 = r8.$isDarkMode
                android.graphics.Bitmap r9 = com.paytm.android.receivemoney.GU39Hcg.yxejkub(r4, r9, r5, r1, r6)
                if (r9 == 0) goto L8d
                com.paytm.android.receivemoney.GU39Hcg r1 = com.paytm.android.receivemoney.GU39Hcg.this
                androidx.fragment.app.FragmentActivity r4 = r8.$activityContext
                java.lang.String r5 = com.paytm.android.receivemoney.GU39Hcg.bsO5Vo(r1)
                r8.L$0 = r2
                r8.label = r3
                java.lang.Object r9 = com.paytm.android.receivemoney.GU39Hcg.eTQUrp(r1, r4, r9, r5, r8)
                if (r9 != r0) goto L99
            L8c:
                return r0
            L8d:
                androidx.fragment.app.FragmentActivity r9 = r8.$activityContext
                java.lang.String r0 = "Data is not available to share"
                r1 = 0
                android.widget.Toast r9 = android.widget.Toast.makeText(r9, r0, r1)
                r9.show()
            L99:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.receivemoney.GU39Hcg.Bv3FS.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Bv3FS) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.android.receivemoney.GU39Hcg$GU39Hcg, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1156GU39Hcg extends SuspendLambda implements Function2 {
        final /* synthetic */ FragmentActivity $activityContext;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1156GU39Hcg(FragmentActivity fragmentActivity, Continuation<? super C1156GU39Hcg> continuation) {
            super(2, continuation);
            this.$activityContext = fragmentActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GU39Hcg.this.new C1156GU39Hcg(this.$activityContext, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            GU39Hcg.this.rrOpSI().lJEvO(this.$activityContext);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C1156GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ GU39Hcg njNibPNp;

            public MY3jR(GU39Hcg gU39Hcg) {
                this.njNibPNp = gU39Hcg;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(O3.MY3jR mY3jR, Continuation continuation) {
                if (mY3jR instanceof O3.MY3jR.AbstractC0136MY3jR) {
                    this.njNibPNp.yiLiUsMh("Bank Profile Data changed -> state: " + mY3jR);
                    this.njNibPNp.myMyVU(true);
                } else if (mY3jR instanceof O3.MY3jR.RFQ3AA8) {
                    this.njNibPNp.yiLiUsMh("Home Profile Data changed -> state: " + mY3jR);
                    this.njNibPNp.ydGaB1bU();
                } else if (mY3jR instanceof O3.MY3jR.XbU7b.C0141MY3jR) {
                    this.njNibPNp.yiLiUsMh("Payment Received");
                    O3.MY3jR.XbU7b.C0141MY3jR c0141MY3jR = (O3.MY3jR.XbU7b.C0141MY3jR) mY3jR;
                    this.njNibPNp.yiLiUsMh("Payment sender name = " + c0141MY3jR.aXYSYCVY());
                    this.njNibPNp.yiLiUsMh("Payment amount = " + c0141MY3jR.eszJ2B0a());
                    this.njNibPNp.yiLiUsMh("Payment uid = " + c0141MY3jR.zDWsfFRp());
                    this.njNibPNp.yiLiUsMh("Payment source = " + c0141MY3jR.eLbhX59K());
                    if (this.njNibPNp.dNE3s && CollectionsKt.listOf((Object[]) new String[]{"socket", "emqx"}).contains(c0141MY3jR.eLbhX59K())) {
                        this.njNibPNp.rrOpSI().t6NhO2(new D4.W7Cnq5(c0141MY3jR.aXYSYCVY(), c0141MY3jR.eszJ2B0a(), ((D4.XbU7b) this.njNibPNp.rrOpSI().getQrDataStateFlow().getValue()).dUI84().getBankName(), c0141MY3jR.zDWsfFRp()));
                    }
                }
                return Unit.INSTANCE;
            }
        }

        public HicDZW(Continuation<? super HicDZW> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GU39Hcg.this.new HicDZW(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.HicDZW hicDZWZgyCN88q = GU39Hcg.this.vo5p9AUA.zgyCN88q();
                MY3jR mY3jR = new MY3jR(GU39Hcg.this);
                this.label = 1;
                if (hicDZWZgyCN88q.collect(mY3jR, this) == coroutine_suspended) {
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
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ GU39Hcg njNibPNp;

            /* JADX INFO: renamed from: com.paytm.android.receivemoney.GU39Hcg$JQAVH$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public /* synthetic */ class C1157MY3jR {
                public static final /* synthetic */ int[] eszJ2B0a;

                static {
                    int[] iArr = new int[F4.MY3jR.values().length];
                    try {
                        iArr[F4.MY3jR.LOGOUT.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[F4.MY3jR.NEW_LOGIN.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    eszJ2B0a = iArr;
                }
            }

            public MY3jR(GU39Hcg gU39Hcg) {
                this.njNibPNp = gU39Hcg;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(F4.MY3jR mY3jR, Continuation continuation) {
                this.njNibPNp.yiLiUsMh("loginState: " + mY3jR.name());
                int i10 = C1157MY3jR.eszJ2B0a[mY3jR.ordinal()];
                if (i10 == 1) {
                    this.njNibPNp.xnFvJEz = null;
                    this.njNibPNp.rrOpSI().mnnFu();
                } else if (i10 == 2) {
                    Object objAhxwvx7 = this.njNibPNp.rrOpSI().ahxwvx7(this.njNibPNp.njNibPNp, continuation);
                    return objAhxwvx7 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAhxwvx7 : Unit.INSTANCE;
                }
                return Unit.INSTANCE;
            }
        }

        public JQAVH(Continuation<? super JQAVH> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GU39Hcg.this.new JQAVH(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.HicDZW hicDZWYiLiUsMh = GU39Hcg.this.vo5p9AUA.yiLiUsMh();
                MY3jR mY3jR = new MY3jR(GU39Hcg.this);
                this.label = 1;
                if (hicDZWYiLiUsMh.collect(mY3jR, this) == coroutine_suspended) {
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
            return ((JQAVH) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Function2 {
        public LNd998w() {
        }

        public static final D4.N1vNRFSd eLbhX59K(QwG7ExJ qwG7ExJ) {
            return (D4.N1vNRFSd) qwG7ExJ.getValue();
        }

        public static final Unit zDWsfFRp(GU39Hcg gU39Hcg, I4.XbU7b event) {
            Intrinsics.checkNotNullParameter(event, "event");
            if (event instanceof I4.XbU7b.MY3jR) {
                gU39Hcg.wZvYQ(((I4.XbU7b.MY3jR) event).eszJ2B0a());
            } else if (event instanceof I4.XbU7b.AAnYcst) {
                gU39Hcg.pXVfQS(((I4.XbU7b.AAnYcst) event).eszJ2B0a());
            } else if (event instanceof I4.XbU7b.RFQ3AA8) {
                gU39Hcg.zlPyDfl(((I4.XbU7b.RFQ3AA8) event).eszJ2B0a());
            } else {
                if (!(event instanceof I4.XbU7b.LNd998w)) {
                    throw new NoWhenBranchMatchedException();
                }
                gU39Hcg.ajI4U(((I4.XbU7b.LNd998w) event).eszJ2B0a());
            }
            return Unit.INSTANCE;
        }

        public final void aXYSYCVY(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1543634940, i10, -1, "com.paytm.android.receivemoney.ReceiveMoneyManagerImpl.SharedProfileView.<anonymous> (ReceiveMoneyManager.kt:332)");
            }
            D4.N1vNRFSd n1vNRFSdELbhX59K = eLbhX59K(androidx.lifecycle.compose.MY3jR.eLbhX59K(GU39Hcg.this.rrOpSI().getProfileDataStateFlow(), null, null, null, sFMiYa, 0, 7));
            sFMiYa.rJCQt16(1760438646);
            boolean zANB31q = sFMiYa.aNB31q(GU39Hcg.this);
            final GU39Hcg gU39Hcg = GU39Hcg.this;
            Object objSgXstV = sFMiYa.sgXstV();
            if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: com.paytm.android.receivemoney.HicDZW
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return GU39Hcg.LNd998w.zDWsfFRp(gU39Hcg, (I4.XbU7b) obj);
                    }
                };
                sFMiYa.z3luKc(objSgXstV);
            }
            sFMiYa.uYRSwDm();
            JmXmcSi.jAM6dcNA(n1vNRFSdELbhX59K, null, (Function1) objSgXstV, sFMiYa, 0, 2);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            aXYSYCVY((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends SuspendLambda implements Function2 {
        final /* synthetic */ String $accRefId;
        final /* synthetic */ Activity $activityContext;
        final /* synthetic */ FragmentManager $fragmentManager;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ FragmentManager gmzPK;
            public final /* synthetic */ GU39Hcg njNibPNp;
            public final /* synthetic */ Activity vo5p9AUA;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class AAnYcst extends SuspendLambda implements Function2 {
                final /* synthetic */ FragmentManager $fragmentManager;
                int label;
                final /* synthetic */ GU39Hcg this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AAnYcst(GU39Hcg gU39Hcg, FragmentManager fragmentManager, Continuation<? super AAnYcst> continuation) {
                    super(2, continuation);
                    this.this$0 = gU39Hcg;
                    this.$fragmentManager = fragmentManager;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AAnYcst(this.this$0, this.$fragmentManager, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.this$0.vo5p9AUA.gOqrBax(this.$fragmentManager, false, this.this$0);
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                    return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: compiled from: Obfuscated */
            public static final class LNd998w extends SuspendLambda implements Function2 {
                final /* synthetic */ Activity $activityContext;
                final /* synthetic */ p127e4.MY3jR $result;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public LNd998w(Activity activity, p127e4.MY3jR mY3jR, Continuation<? super LNd998w> continuation) {
                    super(2, continuation);
                    this.$activityContext = activity;
                    this.$result = mY3jR;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new LNd998w(this.$activityContext, this.$result, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    Toast.makeText(this.$activityContext, ((p127e4.MY3jR.AbstractC1340MY3jR.N1vNRFSd) this.$result).eszJ2B0a(), 0).show();
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                    return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: renamed from: com.paytm.android.receivemoney.GU39Hcg$Lx1jI$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1158MY3jR extends SuspendLambda implements Function2 {
                final /* synthetic */ Activity $activityContext;
                final /* synthetic */ p127e4.MY3jR $result;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C1158MY3jR(Activity activity, p127e4.MY3jR mY3jR, Continuation<? super C1158MY3jR> continuation) {
                    super(2, continuation);
                    this.$activityContext = activity;
                    this.$result = mY3jR;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C1158MY3jR(this.$activityContext, this.$result, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    Toast.makeText(this.$activityContext, ((p127e4.MY3jR.AbstractC1340MY3jR.AAnYcst) this.$result).eszJ2B0a(), 0).show();
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                    return ((C1158MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: compiled from: Obfuscated */
            public static final class N1vNRFSd extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ GU39Hcg this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public N1vNRFSd(GU39Hcg gU39Hcg, Continuation<? super N1vNRFSd> continuation) {
                    super(2, continuation);
                    this.this$0 = gU39Hcg;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new N1vNRFSd(this.this$0, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    FragmentActivity fragmentActivity = this.this$0.njNibPNp;
                    if (!fragmentActivity.isDestroyed() && !fragmentActivity.isFinishing()) {
                        this.this$0.vo5p9AUA.showSessionTimeOutAlert(fragmentActivity, null, null, new NetworkCustomError(), false, true);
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
                final /* synthetic */ FragmentManager $fragmentManager;
                int label;
                final /* synthetic */ GU39Hcg this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public RFQ3AA8(GU39Hcg gU39Hcg, FragmentManager fragmentManager, Continuation<? super RFQ3AA8> continuation) {
                    super(2, continuation);
                    this.this$0 = gU39Hcg;
                    this.$fragmentManager = fragmentManager;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new RFQ3AA8(this.this$0, this.$fragmentManager, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.this$0.vo5p9AUA.gOqrBax(this.$fragmentManager, true, this.this$0);
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                    return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: compiled from: Obfuscated */
            public static final class XbU7b extends SuspendLambda implements Function2 {
                final /* synthetic */ Activity $activityContext;
                final /* synthetic */ p127e4.MY3jR $result;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public XbU7b(Activity activity, p127e4.MY3jR mY3jR, Continuation<? super XbU7b> continuation) {
                    super(2, continuation);
                    this.$activityContext = activity;
                    this.$result = mY3jR;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new XbU7b(this.$activityContext, this.$result, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    Toast.makeText(this.$activityContext, ((p127e4.MY3jR.AbstractC1340MY3jR.W7Cnq5) this.$result).eszJ2B0a(), 0).show();
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                    return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            public MY3jR(GU39Hcg gU39Hcg, Activity activity, FragmentManager fragmentManager) {
                this.njNibPNp = gU39Hcg;
                this.vo5p9AUA = activity;
                this.gmzPK = fragmentManager;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(p127e4.MY3jR mY3jR, Continuation continuation) {
                this.njNibPNp.yiLiUsMh("Check Balance Result: " + mY3jR);
                if (mY3jR instanceof p127e4.MY3jR.AbstractC1340MY3jR.C1341MY3jR) {
                    this.njNibPNp.rrOpSI().ygu2r(false);
                } else {
                    if (mY3jR instanceof p127e4.MY3jR.AbstractC1340MY3jR.AAnYcst) {
                        this.njNibPNp.rrOpSI().ygu2r(false);
                        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(this.njNibPNp.vskcqLTQ, new C1158MY3jR(this.vo5p9AUA, mY3jR, null), continuation);
                        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
                    }
                    if (mY3jR instanceof p127e4.MY3jR.AbstractC1340MY3jR.RFQ3AA8) {
                        this.njNibPNp.rrOpSI().ygu2r(false);
                        Object objDUI85 = kotlinx.coroutines.HicDZW.dUI84(this.njNibPNp.vskcqLTQ, new AAnYcst(this.njNibPNp, this.gmzPK, null), continuation);
                        return objDUI85 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI85 : Unit.INSTANCE;
                    }
                    if (mY3jR instanceof p127e4.MY3jR.AbstractC1340MY3jR.LNd998w) {
                        this.njNibPNp.rrOpSI().ygu2r(false);
                        Object objDUI86 = kotlinx.coroutines.HicDZW.dUI84(this.njNibPNp.vskcqLTQ, new RFQ3AA8(this.njNibPNp, this.gmzPK, null), continuation);
                        return objDUI86 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI86 : Unit.INSTANCE;
                    }
                    if (mY3jR instanceof p127e4.MY3jR.AbstractC1340MY3jR.N1vNRFSd) {
                        this.njNibPNp.rrOpSI().ygu2r(false);
                        Object objDUI87 = kotlinx.coroutines.HicDZW.dUI84(this.njNibPNp.vskcqLTQ, new LNd998w(this.vo5p9AUA, mY3jR, null), continuation);
                        return objDUI87 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI87 : Unit.INSTANCE;
                    }
                    if (mY3jR instanceof p127e4.MY3jR.AbstractC1340MY3jR.XbU7b) {
                        this.njNibPNp.rrOpSI().ygu2r(false);
                        Object objDUI88 = kotlinx.coroutines.HicDZW.dUI84(this.njNibPNp.vskcqLTQ, new N1vNRFSd(this.njNibPNp, null), continuation);
                        return objDUI88 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI88 : Unit.INSTANCE;
                    }
                    if (mY3jR instanceof p127e4.MY3jR.AbstractC1340MY3jR.W7Cnq5) {
                        this.njNibPNp.rrOpSI().ygu2r(false);
                        Object objDUI89 = kotlinx.coroutines.HicDZW.dUI84(this.njNibPNp.vskcqLTQ, new XbU7b(this.vo5p9AUA, mY3jR, null), continuation);
                        return objDUI89 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI89 : Unit.INSTANCE;
                    }
                    if (Intrinsics.areEqual(mY3jR, e4.MY3jR.AAnYcst.eszJ2B0a)) {
                        this.njNibPNp.rrOpSI().ygu2r(false);
                    } else if (Intrinsics.areEqual(mY3jR, e4.MY3jR.RFQ3AA8.eszJ2B0a)) {
                        this.njNibPNp.rrOpSI().ygu2r(true);
                    } else {
                        if (!(mY3jR instanceof e4.MY3jR.LNd998w)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        String strEszJ2B0a = ((e4.MY3jR.LNd998w) mY3jR).eszJ2B0a();
                        this.njNibPNp.yiLiUsMh("Available Balance: " + strEszJ2B0a);
                        String strCeTXybVl = GU39Hcg.ceTXybVl(this.njNibPNp, strEszJ2B0a, null, 2, null);
                        if (strCeTXybVl == null) {
                            strCeTXybVl = "";
                        }
                        GU39Hcg gU39Hcg = this.njNibPNp;
                        StringBuilder sb2 = new StringBuilder();
                        if (strCeTXybVl.length() > 0) {
                            sb2.append(gU39Hcg.xINpNt2d.getString(p760z3.VI3TfJlk.pd_balance));
                            sb2.append(" ");
                            sb2.append(strCeTXybVl);
                        }
                        this.njNibPNp.rrOpSI().mpAwBV(sb2.toString());
                    }
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Lx1jI(Activity activity, String str, FragmentManager fragmentManager, Continuation<? super Lx1jI> continuation) {
            super(2, continuation);
            this.$activityContext = activity;
            this.$accRefId = str;
            this.$fragmentManager = fragmentManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GU39Hcg.this.new Lx1jI(this.$activityContext, this.$accRefId, this.$fragmentManager, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.HicDZW hicDZWZ3luKc = GU39Hcg.this.vo5p9AUA.z3luKc(this.$activityContext, this.$accRefId);
                MY3jR mY3jR = new MY3jR(GU39Hcg.this, this.$activityContext, this.$fragmentManager);
                this.label = 1;
                if (hicDZWZ3luKc.collect(mY3jR, this) == coroutine_suspended) {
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
            return ((Lx1jI) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function3 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke(((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) obj3);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            boolean z10 = this.Z$0;
            boolean z11 = this.Z$1;
            if (z10 && z11) {
                GU39Hcg.this.rrOpSI().rOicYIrx();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(boolean z10, boolean z11, Continuation<? super Unit> continuation) {
            MY3jR mY3jR = GU39Hcg.this.new MY3jR(continuation);
            mY3jR.Z$0 = z10;
            mY3jR.Z$1 = z11;
            return mY3jR.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements Function2 {
        public final /* synthetic */ QwG7ExJ vo5p9AUA;

        public N1vNRFSd(QwG7ExJ qwG7ExJ) {
            this.vo5p9AUA = qwG7ExJ;
        }

        public static final boolean dUI84(QwG7ExJ qwG7ExJ) {
            return ((Boolean) qwG7ExJ.getValue()).booleanValue();
        }

        public static final D4.W7Cnq5 ivfTYNl(FjjWA4N fjjWA4N) {
            return (D4.W7Cnq5) fjjWA4N.getValue();
        }

        public static final boolean osx7Pl0E(FjjWA4N fjjWA4N) {
            return ivfTYNl(fjjWA4N).getAmount().length() > 0 && ivfTYNl(fjjWA4N).getName().length() > 0;
        }

        public static final Unit zDWsfFRp(GU39Hcg gU39Hcg, G4.RFQ3AA8 event) {
            Intrinsics.checkNotNullParameter(event, "event");
            if (event instanceof G4.RFQ3AA8.MY3jR) {
                gU39Hcg.kOOHmYh(((G4.RFQ3AA8.MY3jR) event).eszJ2B0a());
            } else if (Intrinsics.areEqual(event, G4.RFQ3AA8.AAnYcst.eszJ2B0a)) {
                gU39Hcg.akPTh9t();
            } else if (event instanceof G4.RFQ3AA8.LNd998w) {
                gU39Hcg.dhljW(((G4.RFQ3AA8.LNd998w) event).eszJ2B0a());
            } else if (event instanceof G4.RFQ3AA8.XbU7b) {
                gU39Hcg.baBvqf(((G4.RFQ3AA8.XbU7b) event).eszJ2B0a());
            } else if (Intrinsics.areEqual(event, G4.RFQ3AA8.C0057RFQ3AA8.eszJ2B0a)) {
                gU39Hcg.htsFy();
            } else {
                if (!Intrinsics.areEqual(event, G4.RFQ3AA8.N1vNRFSd.eszJ2B0a)) {
                    throw new NoWhenBranchMatchedException();
                }
                gU39Hcg.gbFHS2();
            }
            return Unit.INSTANCE;
        }

        public final void eLbhX59K(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1593655127, i10, -1, "com.paytm.android.receivemoney.ReceiveMoneyManagerImpl.SharedQRCodeView.<anonymous> (ReceiveMoneyManager.kt:351)");
            }
            sFMiYa.rJCQt16(434877231);
            final GU39Hcg gU39Hcg = GU39Hcg.this;
            Object objSgXstV = sFMiYa.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: com.paytm.android.receivemoney.JQAVH
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return GU39Hcg.N1vNRFSd.zDWsfFRp(gU39Hcg, (G4.RFQ3AA8) obj);
                    }
                };
                sFMiYa.z3luKc(objSgXstV);
            }
            Function1 function1 = (Function1) objSgXstV;
            sFMiYa.uYRSwDm();
            com.paytm.android.receivemoney.flippable.AAnYcst aAnYcstEszJ2B0a = com.paytm.android.receivemoney.flippable.RFQ3AA8.eszJ2B0a(sFMiYa, 0);
            D4.W7Cnq5 w7Cnq5RJCQt16 = GU39Hcg.qLLw0g(this.vo5p9AUA).rJCQt16();
            sFMiYa.rJCQt16(434912061);
            boolean zMTWLV = sFMiYa.mTWLV(w7Cnq5RJCQt16);
            QwG7ExJ qwG7ExJ = this.vo5p9AUA;
            Object objSgXstV2 = sFMiYa.sgXstV();
            if (zMTWLV || objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = AWBQ0Hz.ivfTYNl(GU39Hcg.qLLw0g(qwG7ExJ).rJCQt16(), null, 2, null);
                sFMiYa.z3luKc(objSgXstV2);
            }
            final FjjWA4N fjjWA4N = (FjjWA4N) objSgXstV2;
            sFMiYa.uYRSwDm();
            D4.W7Cnq5 w7Cnq5IvfTYNl = ivfTYNl(fjjWA4N);
            sFMiYa.rJCQt16(434915751);
            boolean zMTWLV2 = sFMiYa.mTWLV(w7Cnq5IvfTYNl);
            Object objSgXstV3 = sFMiYa.sgXstV();
            if (zMTWLV2 || objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = SvaBAkIt.ivfTYNl(new Function0() { // from class: com.paytm.android.receivemoney.Lx1jI
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(GU39Hcg.N1vNRFSd.osx7Pl0E(fjjWA4N));
                    }
                });
                sFMiYa.z3luKc(objSgXstV3);
            }
            sFMiYa.uYRSwDm();
            if (dUI84((QwG7ExJ) objSgXstV3)) {
                aAnYcstEszJ2B0a.eszJ2B0a();
                GU39Hcg.this.gOqrBax();
            }
            if (GU39Hcg.qLLw0g(this.vo5p9AUA).eImdmIyv()) {
                sFMiYa.rJCQt16(597833192);
                HUx1xD.eLbhX59K(GU39Hcg.qLLw0g(this.vo5p9AUA), null, aAnYcstEszJ2B0a, function1, sFMiYa, (com.paytm.android.receivemoney.flippable.AAnYcst.osx7Pl0E << 6) | 3072, 2);
                sFMiYa.uYRSwDm();
            } else {
                sFMiYa.rJCQt16(598042473);
                HUx1xD.ivfTYNl(GU39Hcg.qLLw0g(this.vo5p9AUA), null, aAnYcstEszJ2B0a, function1, sFMiYa, (com.paytm.android.receivemoney.flippable.AAnYcst.osx7Pl0E << 6) | 3072, 2);
                sFMiYa.uYRSwDm();
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            eLbhX59K((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            RFQ3AA8 rfq3aa8 = GU39Hcg.this.new RFQ3AA8(continuation);
            rfq3aa8.L$0 = obj;
            return rfq3aa8;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Pair pair = (Pair) this.L$0;
            boolean zBooleanValue = ((Boolean) pair.component1()).booleanValue();
            D4.LNd998w lNd998w = (D4.LNd998w) pair.component2();
            if (!zBooleanValue) {
                return Unit.INSTANCE;
            }
            if (lNd998w == null) {
                GU39Hcg.this.xnFvJEz = null;
            } else if (!Intrinsics.areEqual(lNd998w.getTag(), GU39Hcg.this.xnFvJEz)) {
                GU39Hcg.this.xnFvJEz = lNd998w.getTag();
                GU39Hcg.this.rrOpSI().aaT6EaG(lNd998w);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Pair<Boolean, D4.LNd998w> pair, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(pair, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa extends SuspendLambda implements Function2 {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ Context $context;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SFMiYa(Context context, Bitmap bitmap, Continuation<? super SFMiYa> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$bitmap = bitmap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            SFMiYa sFMiYa = new SFMiYa(this.$context, this.$bitmap, continuation);
            sFMiYa.L$0 = obj;
            return sFMiYa;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM429constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Context context = this.$context;
            Bitmap bitmap = this.$bitmap;
            try {
                Result.Companion companion = Result.INSTANCE;
                FilesKt.deleteRecursively(new File(context.getCacheDir(), "paytmdiscovery/receive_money"));
                File file = new File(context.getCacheDir(), "paytmdiscovery/receive_money");
                file.mkdirs();
                FileOutputStream fileOutputStream = new FileOutputStream(file + "/receive_money_image.png");
                bitmap.compress(Bitmap.CompressFormat.PNG, 90, fileOutputStream);
                fileOutputStream.close();
                objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            Result.m432exceptionOrNullimpl(objM429constructorimpl);
            File file2 = new File(new File(this.$context.getCacheDir(), "paytmdiscovery/receive_money"), "/receive_money_image.png");
            Context context2 = this.$context;
            return FileProvider.oZ7qYn(context2, context2.getPackageName() + ".provider", file2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Uri> continuation) {
            return ((SFMiYa) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public VVpVRy(Continuation<? super VVpVRy> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GU39Hcg.this.e13FQ6(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        final /* synthetic */ FragmentActivity $activityContext;
        final /* synthetic */ boolean $isForcedUpdate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(FragmentActivity fragmentActivity, boolean z10, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$activityContext = fragmentActivity;
            this.$isForcedUpdate = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GU39Hcg.this.new W7Cnq5(this.$activityContext, this.$isForcedUpdate, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                VPDReceiveMoney vPDReceiveMoneyRrOpSI = GU39Hcg.this.rrOpSI();
                FragmentActivity fragmentActivity = this.$activityContext;
                boolean z10 = this.$isForcedUpdate;
                this.label = 1;
                if (vPDReceiveMoneyRrOpSI.cS1hSU(fragmentActivity, z10, this) == coroutine_suspended) {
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
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements Function2 {
        public final /* synthetic */ Bitmap gmzPK;
        public final /* synthetic */ boolean njNibPNp;
        public final /* synthetic */ boolean vo5p9AUA;
        public final /* synthetic */ D4.N1vNRFSd xINpNt2d;
        public final /* synthetic */ Bitmap zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function2 {
            public final /* synthetic */ Bitmap gmzPK;
            public final /* synthetic */ boolean njNibPNp;
            public final /* synthetic */ Bitmap vo5p9AUA;
            public final /* synthetic */ D4.N1vNRFSd zYD7SXW6;

            public MY3jR(boolean z10, Bitmap bitmap, Bitmap bitmap2, D4.N1vNRFSd n1vNRFSd) {
                this.njNibPNp = z10;
                this.vo5p9AUA = bitmap;
                this.gmzPK = bitmap2;
                this.zYD7SXW6 = n1vNRFSd;
            }

            public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(136599944, i10, -1, "com.paytm.android.receivemoney.ReceiveMoneyManagerImpl.createQRBitmapToShare.<anonymous>.<anonymous> (ReceiveMoneyManager.kt:587)");
                }
                if (this.njNibPNp) {
                    sFMiYa.rJCQt16(979409199);
                    H4.RFQ3AA8.eLbhX59K(this.vo5p9AUA, this.gmzPK, this.zYD7SXW6.getUserName(), this.zYD7SXW6.getVpa(), null, sFMiYa, 0, 16);
                    sFMiYa.uYRSwDm();
                } else {
                    sFMiYa.rJCQt16(979687765);
                    H4.RFQ3AA8.ivfTYNl(this.vo5p9AUA, this.gmzPK, this.zYD7SXW6.getUserName(), this.zYD7SXW6.getVpa(), null, sFMiYa, 0, 16);
                    sFMiYa.uYRSwDm();
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                eszJ2B0a((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        public XbU7b(boolean z10, boolean z11, Bitmap bitmap, Bitmap bitmap2, D4.N1vNRFSd n1vNRFSd) {
            this.njNibPNp = z10;
            this.vo5p9AUA = z11;
            this.gmzPK = bitmap;
            this.zYD7SXW6 = bitmap2;
            this.xINpNt2d = n1vNRFSd;
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1669302411, i10, -1, "com.paytm.android.receivemoney.ReceiveMoneyManagerImpl.createQRBitmapToShare.<anonymous> (ReceiveMoneyManager.kt:586)");
            }
            ZKBAd.aXYSYCVY(this.njNibPNp, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(136599944, true, new MY3jR(this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, this.xINpNt2d), sFMiYa, 54), sFMiYa, 48, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            eszJ2B0a((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public GU39Hcg(FragmentActivity activity, O3.RFQ3AA8 communicator, H3.MY3jR configStore, K3.MY3jR prefs, com.paytm.android.pd.common.manager.utility.MY3jR utility, NUIvmoc receiveMoneyViewModelProvider, UjGBKKw ioDispatcher, UjGBKKw mainDispatcher) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        Intrinsics.checkNotNullParameter(configStore, "configStore");
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        Intrinsics.checkNotNullParameter(utility, "utility");
        Intrinsics.checkNotNullParameter(receiveMoneyViewModelProvider, "receiveMoneyViewModelProvider");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        this.njNibPNp = activity;
        this.vo5p9AUA = communicator;
        this.gmzPK = configStore;
        this.zYD7SXW6 = prefs;
        this.xINpNt2d = utility;
        this.fdmP9GD = ioDispatcher;
        this.vskcqLTQ = mainDispatcher;
        VPDReceiveMoney vPDReceiveMoneyEszJ2B0a = receiveMoneyViewModelProvider.eszJ2B0a(activity);
        this.i2VlO = vPDReceiveMoneyEszJ2B0a;
        this.zigsCJW = LazyKt.lazy(new Function0() { // from class: com.paytm.android.receivemoney.LNd998w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return GU39Hcg.iQPti(this.njNibPNp);
            }
        });
        ItX6BnZf itX6BnZfEszJ2B0a = FsJiNjAN.eszJ2B0a(Boolean.FALSE);
        this.bBHqyf = itX6BnZfEszJ2B0a;
        this.ca3iT = activity.getActivityResultRegistry().uTIfLNK0("SET_PIN", new bvyou.JQAVH(), new by9d0b1.MY3jR() { // from class: com.paytm.android.receivemoney.N1vNRFSd
            @Override // by9d0b1.MY3jR
            public final void eszJ2B0a(Object obj) {
                GU39Hcg.q1ORKN(this.eszJ2B0a, (ActivityResult) obj);
            }
        });
        bzHsCEa();
        jNLC3lHE();
        kotlinx.coroutines.flow.Lx1jI.ydGaB1bU(kotlinx.coroutines.flow.Lx1jI.ceTXybVl(itX6BnZfEszJ2B0a, vPDReceiveMoneyEszJ2B0a.getProfileDataLoadedFlow(), new MY3jR(null)), CuakH3s9.eszJ2B0a(vPDReceiveMoneyEszJ2B0a));
        kotlinx.coroutines.flow.Lx1jI.ydGaB1bU(kotlinx.coroutines.flow.Lx1jI.rrOpSI(kotlinx.coroutines.flow.Lx1jI.q1ORKN(itX6BnZfEszJ2B0a, vPDReceiveMoneyEszJ2B0a.getProfileDataStateFlow(), new AAnYcst(null)), new RFQ3AA8(null)), CuakH3s9.eszJ2B0a(vPDReceiveMoneyEszJ2B0a));
    }

    public static /* synthetic */ String ceTXybVl(GU39Hcg gU39Hcg, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "₹";
        }
        return gU39Hcg.egsKh(str, str2);
    }

    private final String egsKh(String str, String str2) {
        if (str == null) {
            return null;
        }
        return str2 + this.xINpNt2d.osx7Pl0E(str);
    }

    public static final U080F iQPti(GU39Hcg gU39Hcg) {
        return p760z3.RFQ3AA8.eszJ2B0a().sMxPLer().eszJ2B0a(gU39Hcg.gmzPK.gGesuy64());
    }

    private final void jdF33N(String str) {
        FragmentActivity fragmentActivity = this.njNibPNp;
        if (fragmentActivity.isDestroyed() || fragmentActivity.isFinishing()) {
            return;
        }
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        oqgjooY(fragmentActivity, supportFragmentManager, str);
    }

    private final void oFBLnx7(String str, String str2) {
        FragmentActivity fragmentActivity = this.njNibPNp;
        if (fragmentActivity.isDestroyed() || fragmentActivity.isFinishing()) {
            return;
        }
        O3.RFQ3AA8.MY3jR.aXYSYCVY(this.vo5p9AUA, fragmentActivity, str, "FPDReceiveMoney", str2, null, 16, null);
    }

    public static final void q1ORKN(GU39Hcg gU39Hcg, ActivityResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.getNet.one97.paytm.nativesdk.Constants.SDKConstants.GA_KEY_RESULT_CODE java.lang.String() == -1) {
            gU39Hcg.myMyVU(true);
        }
    }

    public static final D4.XbU7b qLLw0g(QwG7ExJ qwG7ExJ) {
        return (D4.XbU7b) qwG7ExJ.getValue();
    }

    public static /* synthetic */ void sgXstV(GU39Hcg gU39Hcg, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        gU39Hcg.myMyVU(z10);
    }

    public static final int supclA(List list, GU39Hcg gU39Hcg) {
        String string;
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Item item = (Item) it2.next();
            Boolean boolValueOf = null;
            String tag = item != null ? item.getTag() : null;
            SFJsonObject customProperties = item.getCustomProperties();
            Integer intOrNull = (customProperties == null || (string = customProperties.getString("t_c_value")) == null) ? null : StringsKt.toIntOrNull(string);
            SFJsonObject viewPropertiesMap = item.getViewPropertiesMap();
            Object obj = viewPropertiesMap != null ? viewPropertiesMap.get((Object) "priority") : null;
            if (tag != null && tag.length() != 0) {
                boolValueOf = Boolean.valueOf(gU39Hcg.hOK23P5(tag, intOrNull));
            }
            gU39Hcg.yiLiUsMh("  item: tag=" + tag + ", name=" + item.getmName() + ", properties.priority=" + obj + ", mPriority=" + item.getmPriority() + ", completed=" + boolValueOf);
        }
        return list.size();
    }

    public static final Unit yRhi0ouT() {
        return Unit.INSTANCE;
    }

    private final void z3luKc(String str) {
        if (str.length() == 0) {
            return;
        }
        FragmentActivity fragmentActivity = this.njNibPNp;
        if (fragmentActivity.isFinishing() || fragmentActivity.isDestroyed()) {
            return;
        }
        this.vo5p9AUA.osx7Pl0E(fragmentActivity, str);
    }

    public final Item aNB31q(View view) {
        Object obj;
        Object next;
        Object objM429constructorimpl;
        List<Item> items = view.getItems();
        Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
        Iterator<T> it2 = items.iterator();
        do {
            obj = null;
            if (it2.hasNext()) {
                next = it2.next();
                Item item = (Item) next;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    SFJsonObject customProperties = item.getCustomProperties();
                    objM429constructorimpl = Result.m429constructorimpl(Boolean.valueOf(Intrinsics.areEqual(customProperties != null ? customProperties.getString("custom_type") : null, "qr_widget")));
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
                }
                Result.m432exceptionOrNullimpl(objM429constructorimpl);
                Boolean bool = Boolean.FALSE;
                if (Result.m435isFailureimpl(objM429constructorimpl)) {
                    objM429constructorimpl = bool;
                }
            }
            return (Item) obj;
        } while (!((Boolean) objM429constructorimpl).booleanValue());
        obj = next;
        return (Item) obj;
    }

    @Override // O3.AAnYcst
    public void aXYSYCVY() {
        qCP0O(((D4.XbU7b) this.i2VlO.getQrDataStateFlow().getValue()).dUI84().getBankAccRefId());
    }

    public void ajI4U(android.view.View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        FragmentActivity fragmentActivity = this.njNibPNp;
        if (fragmentActivity.isFinishing() || fragmentActivity.isDestroyed() || this.pz7TsV != null) {
            return;
        }
        if (!this.dNE3s || !m7KrVcu().invoke()) {
            yiLiUsMh("Avatar tooltip not shown as per the app manager config");
            return;
        }
        Long autoDismissDuration = this.gmzPK.gGesuy64().getAutoDismissDuration();
        android.view.View viewInflate = LayoutInflater.from(fragmentActivity).inflate(p760z3.VVpVRy.pd_receive_money_avatar_tooltip, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate);
        this.pz7TsV = new Nc.VI3TfJlk.MY3jR(fragmentActivity, viewInflate, view).q1ORKN(false).eLbhX59K(autoDismissDuration != null ? autoDismissDuration.longValue() : SprintConfig.DEFAULT_CACHE_TIMEOUT).qLLw0g(ECK8f.BOTTOM).zDWsfFRp(p760z3.GU39Hcg.surface3, p760z3.GU39Hcg.borderNeutralMedium).osx7Pl0E(Nc.MY3jR.LEADING).dUI84(Nc.AAnYcst.CUSTOM_VIEW_FLOATING).rjljd6i(new Function0() { // from class: com.paytm.android.receivemoney.XbU7b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return GU39Hcg.yRhi0ouT();
            }
        }).eszJ2B0a();
        this.zYD7SXW6.qLLw0g(System.currentTimeMillis());
        this.i2VlO.mO2eijT();
        Nc.VI3TfJlk vI3TfJlk = this.pz7TsV;
        if (vI3TfJlk != null) {
            vI3TfJlk.bsO5Vo();
        }
    }

    public void akPTh9t() {
        String strHtsFy = this.vo5p9AUA.htsFy("mt_linked_bank_acc_popup", "");
        yiLiUsMh("deepLink: -> " + strHtsFy);
        if (strHtsFy == null || strHtsFy.length() == 0) {
            return;
        }
        this.i2VlO.zY0gbzI();
        z3luKc(strHtsFy);
    }

    public void baBvqf(boolean z10) {
        FragmentActivity fragmentActivity = this.njNibPNp;
        if (fragmentActivity.isFinishing() || fragmentActivity.isDestroyed()) {
            return;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(fragmentActivity), null, null, new Bv3FS(z10, fragmentActivity, null), 3, null);
    }

    public final void bzHsCEa() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this.i2VlO), null, null, new HicDZW(null), 3, null);
    }

    public final Item cn2fu(View view) {
        View view2;
        Object next;
        SFJsonObject customProperties;
        String string;
        ArrayList arrayList;
        Object next2;
        Intrinsics.checkNotNullParameter(view, "view");
        ArrayList<View> subViews = view.getSubViews();
        if (subViews != null) {
            Iterator<T> it2 = subViews.iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (!Intrinsics.areEqual(((View) next2).getmViewTag(), "upgrade_upi_y_strip"));
            view2 = (View) next2;
        } else {
            view2 = null;
        }
        if (view2 == null) {
            ArrayList<View> subViews2 = view.getSubViews();
            if (subViews2 != null) {
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(subViews2, 10));
                Iterator<T> it3 = subViews2.iterator();
                while (it3.hasNext()) {
                    arrayList.add(((View) it3.next()).getmViewTag());
                }
            } else {
                arrayList = null;
            }
            yiLiUsMh("No subView with view_tag='upgrade_upi_y_strip' found. Available: " + arrayList);
        }
        final List<Item> items = view2 != null ? view2.getItems() : null;
        List<Item> list = items;
        if (list == null || list.isEmpty()) {
            yiLiUsMh("No subView items found for yellow strip");
            return null;
        }
        yiLiUsMh("Yellow strip subView items count: " + new Function0() { // from class: com.paytm.android.receivemoney.W7Cnq5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(GU39Hcg.supclA(items, this));
            }
        }.invoke());
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : items) {
            Item item = (Item) obj;
            String tag = item != null ? item.getTag() : null;
            Integer intOrNull = (item == null || (customProperties = item.getCustomProperties()) == null || (string = customProperties.getString("t_c_value")) == null) ? null : StringsKt.toIntOrNull(string);
            if (tag != null && tag.length() != 0 && !hOK23P5(tag, intOrNull)) {
                arrayList2.add(obj);
            }
        }
        Iterator it4 = arrayList2.iterator();
        if (it4.hasNext()) {
            next = it4.next();
            if (it4.hasNext()) {
                Long l10 = ((Item) next).getmPriority();
                long jLongValue = l10 != null ? l10.longValue() : Long.MAX_VALUE;
                do {
                    Object next3 = it4.next();
                    Long l11 = ((Item) next3).getmPriority();
                    long jLongValue2 = l11 != null ? l11.longValue() : Long.MAX_VALUE;
                    if (jLongValue > jLongValue2) {
                        next = next3;
                        jLongValue = jLongValue2;
                    }
                } while (it4.hasNext());
            }
        } else {
            next = null;
        }
        Item item2 = (Item) next;
        yiLiUsMh("Yellow strip selected item: tag=" + (item2 != null ? item2.getTag() : null) + ", name=" + (item2 != null ? item2.getmName() : null));
        return item2;
    }

    public final Item d3penA(View view) {
        Object obj;
        Object next;
        Object objM429constructorimpl;
        List<Item> items = view.getItems();
        Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
        Iterator<T> it2 = items.iterator();
        do {
            obj = null;
            if (it2.hasNext()) {
                next = it2.next();
                Item item = (Item) next;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    SFJsonObject customProperties = item.getCustomProperties();
                    objM429constructorimpl = Result.m429constructorimpl(Boolean.valueOf(Intrinsics.areEqual(customProperties != null ? customProperties.getString("custom_type") : null, "add_qr_cta")));
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
                }
                Result.m432exceptionOrNullimpl(objM429constructorimpl);
                Boolean bool = Boolean.FALSE;
                if (Result.m435isFailureimpl(objM429constructorimpl)) {
                    objM429constructorimpl = bool;
                }
            }
            return (Item) obj;
        } while (!((Boolean) objM429constructorimpl).booleanValue());
        obj = next;
        return (Item) obj;
    }

    public void dhljW(C4.MY3jR operation) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        yiLiUsMh("onPerformBankOperation() with operation: " + operation);
        if (operation instanceof C4.AAnYcst) {
            jdF33N(((C4.AAnYcst) operation).eszJ2B0a());
        } else {
            if (!(operation instanceof C4.RFQ3AA8)) {
                throw new NoWhenBranchMatchedException();
            }
            qCP0O(((C4.RFQ3AA8) operation).eszJ2B0a());
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e13FQ6(Context context, Bitmap bitmap, String str, Continuation continuation) {
        VVpVRy vVpVRy;
        if (continuation instanceof VVpVRy) {
            vVpVRy = (VVpVRy) continuation;
            int i10 = vVpVRy.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                vVpVRy.label = i10 - Integer.MIN_VALUE;
            } else {
                vVpVRy = new VVpVRy(continuation);
            }
        } else {
            vVpVRy = new VVpVRy(continuation);
        }
        Object objDUI84 = vVpVRy.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = vVpVRy.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objDUI84);
            UjGBKKw ujGBKKwAXYSYCVY = U3.MY3jR.aXYSYCVY();
            SFMiYa sFMiYa = new SFMiYa(context, bitmap, null);
            vVpVRy.L$0 = context;
            vVpVRy.L$1 = str;
            vVpVRy.label = 1;
            objDUI84 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKwAXYSYCVY, sFMiYa, vVpVRy);
            if (objDUI84 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) vVpVRy.L$1;
            context = (Context) vVpVRy.L$0;
            ResultKt.throwOnFailure(objDUI84);
        }
        Uri uri = (Uri) objDUI84;
        if (uri != null) {
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            Activity activity = (Activity) context;
            Intent intentAddFlags = new AliKj1I.MY3jR(activity).dUI84(uri).zPJpxWz("image/*").rjljd6i(str).ivfTYNl().addFlags(1);
            Intrinsics.checkNotNullExpressionValue(intentAddFlags, "addFlags(...)");
            activity.startActivity(Intent.createChooser(intentAddFlags, "Share via"));
        }
        return Unit.INSTANCE;
    }

    @Override // O3.AAnYcst
    public void eLbhX59K() {
        jdF33N(((D4.XbU7b) this.i2VlO.getQrDataStateFlow().getValue()).dUI84().getBankAccRefId());
    }

    @Override // com.paytm.android.receivemoney.MY3jR
    public void eszJ2B0a(boolean z10, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        sFMiYa.rJCQt16(-88151012);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-88151012, i10, -1, "com.paytm.android.receivemoney.ReceiveMoneyManagerImpl.SharedQRCodeView (ReceiveMoneyManager.kt:348)");
        }
        ZKBAd.aXYSYCVY(z10, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1593655127, true, new N1vNRFSd(androidx.lifecycle.compose.MY3jR.eLbhX59K(this.i2VlO.getQrDataStateFlow(), null, null, null, sFMiYa, 0, 7)), sFMiYa, 54), sFMiYa, (i10 & 14) | 48, 0);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
    }

    public final long f4bPf(View view) {
        Object objM429constructorimpl;
        String string;
        long jLongValue = 3000;
        for (Item item : view.getItems()) {
            if (item != null) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    SFJsonObject customProperties = item.getCustomProperties();
                    objM429constructorimpl = Result.m429constructorimpl((customProperties == null || (string = customProperties.getString("auto_flip_duration")) == null) ? null : Long.valueOf(Long.parseLong(string)));
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
                }
                Result.m432exceptionOrNullimpl(objM429constructorimpl);
                Long l10 = (Long) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
                jLongValue = l10 != null ? l10.longValue() : 3000L;
                if (jLongValue < 0) {
                    break;
                }
            }
        }
        return jLongValue;
    }

    public final Item fIz14cTt(View view) {
        Object obj;
        Object next;
        Object objM429constructorimpl;
        List<Item> items = view.getItems();
        Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
        Iterator<T> it2 = items.iterator();
        do {
            obj = null;
            if (it2.hasNext()) {
                next = it2.next();
                Item item = (Item) next;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    SFJsonObject customProperties = item.getCustomProperties();
                    objM429constructorimpl = Result.m429constructorimpl(Boolean.valueOf(Intrinsics.areEqual(customProperties != null ? customProperties.getString("custom_type") : null, "share_cta")));
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
                }
                Result.m432exceptionOrNullimpl(objM429constructorimpl);
                Boolean bool = Boolean.FALSE;
                if (Result.m435isFailureimpl(objM429constructorimpl)) {
                    objM429constructorimpl = bool;
                }
            }
            return (Item) obj;
        } while (!((Boolean) objM429constructorimpl).booleanValue());
        obj = next;
        return (Item) obj;
    }

    public final Bitmap fk0tr(Bitmap bitmap, Bitmap bitmap2, boolean z10, boolean z11) {
        Exception exc;
        D4.N1vNRFSd n1vNRFSd = (D4.N1vNRFSd) this.i2VlO.getProfileDataStateFlow().getValue();
        Bitmap bitmap3 = null;
        if (n1vNRFSd.getVpa().length() == 0 || n1vNRFSd.getUserName().length() == 0 || bitmap2 == null) {
            return null;
        }
        android.view.View viewInflate = LayoutInflater.from(this.njNibPNp).inflate(p760z3.VVpVRy.pd_layout_share_screenshot_for_receive_money, (ViewGroup) null);
        ((ComposeView) viewInflate.findViewById(p760z3.Bv3FS.composeView)).setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-1669302411, true, new XbU7b(z11, z10, bitmap, bitmap2, n1vNRFSd)));
        android.view.View decorView = this.njNibPNp.getWindow().getDecorView();
        Intrinsics.checkNotNull(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) decorView;
        viewGroup.addView(viewInflate);
        float fOZ7qYn = this.xINpNt2d.oZ7qYn();
        Resources resources = this.njNibPNp.getResources();
        int iApplyDimension = (int) TypedValue.applyDimension(0, fOZ7qYn, resources != null ? resources.getDisplayMetrics() : null);
        viewInflate.setLayoutParams(new ViewGroup.LayoutParams(iApplyDimension, -2));
        viewInflate.measure(android.view.View.MeasureSpec.makeMeasureSpec(iApplyDimension, 1073741824), android.view.View.MeasureSpec.makeMeasureSpec(0, 0));
        viewInflate.layout(0, 0, viewInflate.getMeasuredWidth(), viewInflate.getMeasuredHeight());
        try {
            try {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(viewInflate.getMeasuredWidth(), viewInflate.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                try {
                    Canvas canvas = new Canvas(bitmapCreateBitmap);
                    viewInflate.draw(canvas);
                    canvas.setBitmap(null);
                    return bitmapCreateBitmap;
                } catch (Exception e10) {
                    exc = e10;
                    bitmap3 = bitmapCreateBitmap;
                    oFBLnx7("Bitmap creation failed due to an exception: " + exc, "createBitmap");
                    yiLiUsMh("Bitmap creation failed due to an exception: " + exc);
                    return bitmap3;
                }
            } finally {
                viewGroup.removeView(viewInflate);
            }
        } catch (Exception e11) {
            exc = e11;
        }
    }

    public final Bitmap gA0EO(String str) {
        if (str.length() == 0) {
            return null;
        }
        try {
            URLConnection uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection());
            uRLConnection.connect();
            return BitmapFactory.decodeStream(uRLConnection.getInputStream());
        } catch (Exception e10) {
            oFBLnx7("Avatar Bitmap creation failed due to exception: " + e10, "createAvatarBitmapFromUrl");
            yiLiUsMh("Avatar Bitmap creation failed due to exception: " + e10);
            return null;
        }
    }

    public void gOqrBax() {
        this.i2VlO.lAA5v0F();
    }

    public void gbFHS2() {
        myMyVU(true);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003b  */
    public final boolean hOK23P5(String tag, Integer num) {
        Object objM429constructorimpl;
        Long longOrNull;
        Intrinsics.checkNotNullParameter(tag, "tag");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(SFCacheUtils.INSTANCE.getVerticalData(tag));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = null;
        }
        boolean zBooleanValue = true;
        if (num != null) {
            if (objM429constructorimpl instanceof Number) {
                if (((Number) objM429constructorimpl).intValue() != num.intValue()) {
                    zBooleanValue = false;
                }
            } else if (objM429constructorimpl instanceof String) {
                zBooleanValue = Intrinsics.areEqual(StringsKt.toIntOrNull(StringsKt.trim((CharSequence) objM429constructorimpl).toString()), num);
            } else {
                zBooleanValue = false;
            }
        } else if (objM429constructorimpl instanceof Boolean) {
            zBooleanValue = ((Boolean) objM429constructorimpl).booleanValue();
        } else if (!(objM429constructorimpl instanceof Number) ? !(objM429constructorimpl instanceof String) || (longOrNull = StringsKt.toLongOrNull(StringsKt.trim((CharSequence) objM429constructorimpl).toString())) == null || longOrNull.longValue() != 1 : ((Number) objM429constructorimpl).longValue() != 1) {
            zBooleanValue = false;
        }
        yiLiUsMh("SFCacheUtils.getVerticalData('" + tag + "') = " + objM429constructorimpl + " (type=" + (objM429constructorimpl != null ? objM429constructorimpl.getClass().getSimpleName() : null) + "), completedValue=" + num + ", completed=" + zBooleanValue);
        return zBooleanValue;
    }

    public void htsFy() {
        yiLiUsMh("onLinkBankAccount() called");
        FragmentActivity fragmentActivity = this.njNibPNp;
        if (fragmentActivity.isDestroyed() || fragmentActivity.isFinishing()) {
            return;
        }
        this.i2VlO.bbHLTg0();
        this.vo5p9AUA.osx7Pl0E(fragmentActivity, "paytmmp://upi?featuretype=bank_account_linking&srcVal=ReceiveMoney&source=ReceiveMoney");
    }

    public final void jNLC3lHE() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this.i2VlO), null, null, new JQAVH(null), 3, null);
    }

    public void kOOHmYh(String deepLink) {
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        yiLiUsMh("onAddQRToHomeCTAClicked() with deepLink: " + deepLink);
        this.i2VlO.znIff();
        z3luKc(deepLink);
    }

    public final com.paytm.android.receivemoney.SFMiYa m7KrVcu() {
        return (com.paytm.android.receivemoney.SFMiYa) this.zigsCJW.getValue();
    }

    public final void myMyVU(boolean z10) {
        FragmentActivity fragmentActivity = this.njNibPNp;
        if (fragmentActivity.isDestroyed() || fragmentActivity.isFinishing()) {
            return;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this.i2VlO), null, null, new W7Cnq5(fragmentActivity, z10, null), 3, null);
    }

    public final D4.LNd998w nyeBEo(Item item) {
        String url;
        String label;
        if (item == null) {
            return null;
        }
        String str = item.mTag;
        String str2 = item.getmName();
        String itemSubtitle = item.getItemSubtitle();
        String str3 = item.getmImageUrl();
        ItemCTA cta = item.getCta();
        yiLiUsMh("buildProfileCTAData: tag=" + str + ", name=" + str2 + ", subtitle=" + itemSubtitle + ", imageUrl=" + str3 + ", ctaLabel=" + (cta != null ? cta.getLabel() : null));
        String str4 = item.getmName();
        String strReplace$default = StringsKt.replace$default(str4 == null ? "" : str4, "{{selfPhoneNumber}}", this.vo5p9AUA.pXVfQS(), false, 4, (Object) null);
        String itemSubtitle2 = item.getItemSubtitle();
        String strReplace$default2 = StringsKt.replace$default(itemSubtitle2 == null ? "" : itemSubtitle2, "{{selfPhoneNumber}}", this.vo5p9AUA.pXVfQS(), false, 4, (Object) null);
        ItemCTA cta2 = item.getCta();
        String str5 = (cta2 == null || (label = cta2.getLabel()) == null) ? "" : label;
        ItemCTA cta3 = item.getCta();
        String str6 = (cta3 == null || (url = cta3.getUrl()) == null) ? "" : url;
        Item.LayoutData layout = item.getLayout();
        String bgColor = layout != null ? layout.getBgColor() : null;
        Item.LayoutData layout2 = item.getLayout();
        String textColor = layout2 != null ? layout2.getTextColor() : null;
        ItemCTA cta4 = item.getCta();
        String bgColor2 = cta4 != null ? cta4.getBgColor() : null;
        ItemCTA cta5 = item.getCta();
        String labelTextColor = cta5 != null ? cta5.getLabelTextColor() : null;
        String str7 = item.getmImageUrl();
        String str8 = item.mTag;
        String str9 = str8 == null ? "" : str8;
        String ctCampaignId = item.getCtCampaignId();
        D4.LNd998w lNd998w = new D4.LNd998w(strReplace$default, strReplace$default2, str5, str6, textColor, bgColor, bgColor2, labelTextColor, str7, str9, ctCampaignId == null ? "" : ctCampaignId);
        yiLiUsMh("buildProfileCTAData result: " + lNd998w);
        return lNd998w;
    }

    public final void oqgjooY(Activity activity, FragmentManager fragmentManager, String str) {
        if (str.length() == 0) {
            return;
        }
        this.i2VlO.lRish(G3.LNd998w.RECEIVE_MONEY_CHECK_BALANCE_CLICKED, new String[]{SDKConstants.GA_CHECK_BALANCE_ACTION, "", "", "thin_qr"});
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this.i2VlO), this.fdmP9GD, null, new Lx1jI(activity, str, fragmentManager, null), 2, null);
    }

    @Override // com.paytm.android.receivemoney.MY3jR
    public void osx7Pl0E(boolean z10, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        sFMiYa.rJCQt16(-2117647631);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-2117647631, i10, -1, "com.paytm.android.receivemoney.ReceiveMoneyManagerImpl.SharedProfileView (ReceiveMoneyManager.kt:330)");
        }
        ZKBAd.aXYSYCVY(z10, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1543634940, true, new LNd998w(), sFMiYa, 54), sFMiYa, (i10 & 14) | 48, 0);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
    }

    public void pXVfQS(String str) {
        yiLiUsMh("onProfilePicClicked() with deepLink: " + str);
        if (str == null || str.length() == 0) {
            return;
        }
        this.i2VlO.lLajV96G();
        z3luKc(str);
    }

    public final void qCP0O(String str) {
        by9d0b1.AAnYcst aAnYcst;
        FragmentActivity fragmentActivity = this.njNibPNp;
        if (fragmentActivity.isDestroyed() || fragmentActivity.isFinishing() || (aAnYcst = this.ca3iT) == null) {
            return;
        }
        this.i2VlO.o8XBpFs(fragmentActivity, str, aAnYcst);
    }

    public final VPDReceiveMoney rrOpSI() {
        return this.i2VlO;
    }

    public final String sVizei() {
        String str;
        String str2;
        D4.XbU7b xbU7b = (D4.XbU7b) this.i2VlO.getQrDataStateFlow().getValue();
        D4.N1vNRFSd n1vNRFSd = (D4.N1vNRFSd) this.i2VlO.getProfileDataStateFlow().getValue();
        String strPXVfQS = this.vo5p9AUA.pXVfQS();
        String strRtsRj = xbU7b.rtsRj();
        String str3 = "";
        if (n1vNRFSd.getUserName().length() == 0) {
            str = "";
        } else {
            str = ku.XbU7b.ANY_MARKER + n1vNRFSd.getUserName() + ku.XbU7b.ANY_MARKER;
        }
        String strReplace$default = StringsKt.replace$default(strRtsRj, "{{user_name}}", str, false, 4, (Object) null);
        if (n1vNRFSd.getVpa().length() == 0) {
            str2 = "";
        } else {
            str2 = ku.XbU7b.ANY_MARKER + n1vNRFSd.getVpa() + ku.XbU7b.ANY_MARKER;
        }
        String strReplace$default2 = StringsKt.replace$default(strReplace$default, "{{vpa_handle}}", str2, false, 4, (Object) null);
        if (strPXVfQS.length() != 0) {
            str3 = ku.XbU7b.ANY_MARKER + strPXVfQS + ku.XbU7b.ANY_MARKER;
        }
        return StringsKt.replace$default(strReplace$default2, "{{mobile_number}}", str3, false, 4, (Object) null);
    }

    public void wZvYQ(String deepLink) {
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        yiLiUsMh("onCTAClicked() with deepLink: " + deepLink);
        VPDReceiveMoney vPDReceiveMoney = this.i2VlO;
        vPDReceiveMoney.rGuJugJ(((D4.N1vNRFSd) vPDReceiveMoney.getProfileDataStateFlow().getValue()).getProfileCTAData());
        z3luKc(deepLink);
    }

    public final boolean wtGiK9b(View view) {
        Object objM429constructorimpl;
        List<Item> items = view.getItems();
        Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
        List<Item> list = items;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (Item item : list) {
            try {
                Result.Companion companion = Result.INSTANCE;
                SFJsonObject customProperties = item.getCustomProperties();
                objM429constructorimpl = Result.m429constructorimpl(Boolean.valueOf(Intrinsics.areEqual(customProperties != null ? customProperties.getString("custom_type") : null, "qr_bank_widget")));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            Result.m432exceptionOrNullimpl(objM429constructorimpl);
            Boolean bool = Boolean.FALSE;
            if (Result.m435isFailureimpl(objM429constructorimpl)) {
                objM429constructorimpl = bool;
            }
            if (((Boolean) objM429constructorimpl).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public final void ydGaB1bU() {
        FragmentActivity fragmentActivity = this.njNibPNp;
        if (fragmentActivity.isDestroyed() || fragmentActivity.isFinishing()) {
            return;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this.i2VlO), null, null, new C1156GU39Hcg(fragmentActivity, null), 3, null);
    }

    @Override // com.paytm.android.receivemoney.MY3jR
    public void zDWsfFRp(boolean z10) {
        yiLiUsMh("setScreenActive() called with: isActive = " + z10);
        this.dNE3s = z10;
        if (!z10) {
            this.i2VlO.p5ixf7A();
        }
        this.bBHqyf.setValue(Boolean.valueOf(z10));
    }

    public void zlPyDfl(String vpaToCopy) {
        Intrinsics.checkNotNullParameter(vpaToCopy, "vpaToCopy");
        yiLiUsMh("onVPACopyCTAClicked() with vpaToCopy: " + vpaToCopy);
        FragmentActivity fragmentActivity = this.njNibPNp;
        if (fragmentActivity.isFinishing() || fragmentActivity.isDestroyed()) {
            return;
        }
        this.i2VlO.fxjjp3L();
        p761z4.RFQ3AA8.eszJ2B0a(vpaToCopy, fragmentActivity);
        Toast.makeText(fragmentActivity, p760z3.VI3TfJlk.upi_id_copied, 0).show();
    }

    @Override // com.paytm.android.receivemoney.MY3jR
    public void ivfTYNl(List list) {
        Object objM429constructorimpl;
        String str;
        String[] mBgGradient;
        String string;
        String string2;
        String itemSubtitle;
        ItemCTA cta;
        String url;
        ItemCTA cta2;
        ItemCTA cta3;
        Item.LayoutData layout;
        SFJsonObject customProperties;
        SFJsonObject customProperties2;
        Object next;
        ItemCTA cta4;
        String url2;
        Object objM429constructorimpl2;
        Intrinsics.checkNotNullParameter(list, lqJkkIVotwJU.grlZsrSlPhyHKxB);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            View view = (View) it2.next();
            VPDReceiveMoney vPDReceiveMoney = this.i2VlO;
            String gaKey = view.getGaKey();
            if (gaKey == null) {
                gaKey = "";
            }
            vPDReceiveMoney.mbqfW(gaKey);
            try {
                Result.Companion companion = Result.INSTANCE;
                if (Intrinsics.areEqual(view.getType(), "custom")) {
                    Properties properties = view.getProperties();
                    String customType = properties != null ? properties.getCustomType() : null;
                    if (Intrinsics.areEqual(customType, "user_profile_details")) {
                        List<Item> items = view.getItems();
                        Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
                        Iterator<T> it3 = items.iterator();
                        do {
                            if (!it3.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it3.next();
                            Item item = (Item) next;
                            try {
                                Result.Companion companion2 = Result.INSTANCE;
                                SFJsonObject customProperties3 = item.getCustomProperties();
                                objM429constructorimpl2 = Result.m429constructorimpl(Boolean.valueOf(Intrinsics.areEqual(customProperties3 != null ? customProperties3.getString("custom_type") : null, CJRConstants.EDIT_PROFILE)));
                            } catch (Throwable th2) {
                                Result.Companion companion3 = Result.INSTANCE;
                                objM429constructorimpl2 = Result.m429constructorimpl(ResultKt.createFailure(th2));
                            }
                            Result.m432exceptionOrNullimpl(objM429constructorimpl2);
                            Boolean bool = Boolean.FALSE;
                            if (Result.m435isFailureimpl(objM429constructorimpl2)) {
                                objM429constructorimpl2 = bool;
                            }
                        } while (!((Boolean) objM429constructorimpl2).booleanValue());
                        Item item2 = (Item) next;
                        boolean z10 = item2 != null;
                        String str2 = (item2 == null || (cta4 = item2.getCta()) == null || (url2 = cta4.getUrl()) == null) ? "" : url2;
                        D4.LNd998w lNd998wNyeBEo = nyeBEo(cn2fu(view));
                        D4.N1vNRFSd n1vNRFSd = (D4.N1vNRFSd) this.i2VlO.getProfileDataStateFlow().getValue();
                        String tag = lNd998wNyeBEo != null ? lNd998wNyeBEo.getTag() : null;
                        D4.LNd998w profileCTAData = n1vNRFSd.getProfileCTAData();
                        this.i2VlO.xtQACAHT(!Intrinsics.areEqual(tag, profileCTAData != null ? profileCTAData.getTag() : null) ? D4.N1vNRFSd.copy$default(n1vNRFSd, null, null, null, z10, str2, lNd998wNyeBEo, false, false, false, 455, null) : D4.N1vNRFSd.copy$default(n1vNRFSd, null, null, null, z10, str2, null, false, false, false, 487, null));
                        sgXstV(this, false, 1, null);
                    } else if (Intrinsics.areEqual(customType, "user_qr_details")) {
                        boolean zIsCacheResponse = view.isCacheResponse();
                        yiLiUsMh("isFromCachedResponse: " + zIsCacheResponse);
                        Item itemANB31q = aNB31q(view);
                        String string3 = (itemANB31q == null || (customProperties2 = itemANB31q.getCustomProperties()) == null) ? null : customProperties2.getString("success_animation");
                        String string4 = (itemANB31q == null || (customProperties = itemANB31q.getCustomProperties()) == null) ? null : customProperties.getString("tick_animation");
                        if (itemANB31q == null || (str = itemANB31q.getmImageUrl()) == null) {
                            str = "https://assetscdn1.paytm.com/images/catalog/view_item/3193605/39408782531025618.png";
                        }
                        String str3 = str;
                        boolean zAreEqual = Intrinsics.areEqual(itemANB31q != null ? itemANB31q.getmTag() : null, "golden");
                        if (itemANB31q == null || (layout = itemANB31q.getLayout()) == null || (mBgGradient = layout.getMBgGradient()) == null) {
                            mBgGradient = new String[0];
                        }
                        List list2 = ArraysKt.toList(mBgGradient);
                        String str4 = itemANB31q != null ? itemANB31q.getmTitle() : null;
                        if (str4 == null) {
                            str4 = "";
                        }
                        String itemSubtitle2 = itemANB31q != null ? itemANB31q.getItemSubtitle() : null;
                        if (itemSubtitle2 == null) {
                            itemSubtitle2 = "";
                        }
                        String str5 = itemANB31q != null ? itemANB31q.getmExpiryDate() : null;
                        boolean z11 = itemANB31q != null;
                        String str6 = itemSubtitle2;
                        boolean zWtGiK9b = wtGiK9b(view);
                        boolean z12 = (!zAreEqual || str5 == null || str5.length() == 0) ? false : true;
                        Item itemFIz14cTt = fIz14cTt(view);
                        Item itemD3penA = d3penA(view);
                        long jF4bPf = f4bPf(view);
                        boolean z13 = itemFIz14cTt != null;
                        boolean z14 = itemD3penA != null;
                        if (itemFIz14cTt == null || (cta3 = itemFIz14cTt.getCta()) == null || (string = cta3.getLabel()) == null) {
                            string = this.xINpNt2d.getString(p760z3.VI3TfJlk.pd_share);
                        }
                        if (itemD3penA == null || (cta2 = itemD3penA.getCta()) == null || (string2 = cta2.getLabel()) == null) {
                            string2 = this.xINpNt2d.getString(p760z3.VI3TfJlk.pd_add_qr_to_home_screen);
                        }
                        this.i2VlO.j7Fl83(D4.XbU7b.aXYSYCVY((D4.XbU7b) this.i2VlO.getQrDataStateFlow().getValue(), zAreEqual, str4, str6, str3, null, zWtGiK9b, z11, z12, z13, z14, null, string, string2, (itemD3penA == null || (cta = itemD3penA.getCta()) == null || (url = cta.getUrl()) == null) ? "" : url, null, string3 == null ? "" : string3, string4 == null ? "" : string4, jF4bPf, (!z13 || (itemSubtitle = itemFIz14cTt.getItemSubtitle()) == null) ? "" : itemSubtitle, false, false, false, str5, ComposeList.INSTANCE.eszJ2B0a(list2), zIsCacheResponse, 3687440, null));
                        sgXstV(this, false, 1, null);
                    }
                }
                objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
            } catch (Throwable th3) {
                Result.Companion companion4 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th3));
            }
            if (Result.m432exceptionOrNullimpl(objM429constructorimpl) != null) {
                view.getGaKey();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void yiLiUsMh(String str) {
    }
}
