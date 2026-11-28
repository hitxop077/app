package net.one97.paytm.scanner.fastscan.recents;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.IMpOqqn;
import androidx.lifecycle.O5Z56VT6;
import androidx.lifecycle.RNKsLmd;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.ArrayList;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DfHk7;
import kotlinx.coroutines.H8UuVVi;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.MNBnd;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.RkdvoZ;
import kotlinx.coroutines.flow.HicDZW;
import kotlinx.coroutines.flow.JQAVH;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.chat.content.model.ChatQueryResult;
import net.one97.paytm.common.entity.chat.content.model.MPCChatChannel;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.scanner.fastscan.AXWzg4r;
import net.one97.paytm.scanner.fastscan.view.ScanViewDelegate;
import net.one97.paytm.scanner.helper.ScanRecentCallbacks;
import net.one97.paytm.scanner.models.QrScanSessionLogger;
import net.one97.paytm.scanner.viewmodel.PaySendWalletViewModel;
import net.one97.paytm.scannpay.R;
import net.one97.paytm.scannpay.databinding.ViewRecentsBinding;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class BottomRecentsViewController implements ScanRecentCallbacks {
    public final AXWzg4r aXYSYCVY;
    public final H8UuVVi dUI84;
    public final p134eb.MY3jR eLbhX59K;
    public final boolean eszJ2B0a;
    public final Function0 ivfTYNl;
    public Cm.AAnYcst oZ7qYn;
    public ViewRecentsBinding osx7Pl0E;
    public ArrayList rjljd6i;
    public final p134eb.MY3jR zDWsfFRp;
    public final Lazy zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        int label;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BottomRecentsViewController.this.new AAnYcst(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0036, code lost:
        
            if (kotlinx.coroutines.DfHk7.eszJ2B0a(r4) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r5)
                goto L39
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1a:
                kotlin.ResultKt.throwOnFailure(r5)
                goto L30
            L1e:
                kotlin.ResultKt.throwOnFailure(r5)
                net.one97.paytm.scanner.fastscan.recents.BottomRecentsViewController r5 = net.one97.paytm.scanner.fastscan.recents.BottomRecentsViewController.this
                kotlinx.coroutines.H8UuVVi r5 = net.one97.paytm.scanner.fastscan.recents.BottomRecentsViewController.qLLw0g(r5)
                r4.label = r3
                java.lang.Object r5 = r5.rjljd6i(r4)
                if (r5 != r0) goto L30
                goto L38
            L30:
                r4.label = r2
                java.lang.Object r5 = kotlinx.coroutines.DfHk7.eszJ2B0a(r4)
                if (r5 != r0) goto L39
            L38:
                return r0
            L39:
                net.one97.paytm.scanner.fastscan.recents.BottomRecentsViewController r5 = net.one97.paytm.scanner.fastscan.recents.BottomRecentsViewController.this
                net.one97.paytm.scanner.viewmodel.PaySendWalletViewModel r5 = net.one97.paytm.scanner.fastscan.recents.BottomRecentsViewController.zPJpxWz(r5)
                r5.gUh8W()
                net.one97.paytm.scanner.fastscan.recents.BottomRecentsViewController r5 = net.one97.paytm.scanner.fastscan.recents.BottomRecentsViewController.this
                net.one97.paytm.scanner.fastscan.recents.BottomRecentsViewController.q1ORKN(r5)
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.scanner.fastscan.recents.BottomRecentsViewController.AAnYcst.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ long $callbackReceivedAt;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ long $callbackReceivedAt$inlined;
            final /* synthetic */ HicDZW $this_transform;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class MY3jR implements JQAVH {
                public final /* synthetic */ JQAVH njNibPNp;
                public final /* synthetic */ long vo5p9AUA;

                /* JADX INFO: renamed from: net.one97.paytm.scanner.fastscan.recents.BottomRecentsViewController$LNd998w$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
                public static final class C1972MY3jR extends ContinuationImpl {
                    int label;
                    /* synthetic */ Object result;

                    public C1972MY3jR(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return MY3jR.this.emit(null, this);
                    }
                }

                public MY3jR(JQAVH jqavh, long j10) {
                    this.vo5p9AUA = j10;
                    this.njNibPNp = jqavh;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.JQAVH
                public final Object emit(Object obj, Continuation continuation) {
                    C1972MY3jR c1972MY3jR;
                    if (continuation instanceof C1972MY3jR) {
                        c1972MY3jR = (C1972MY3jR) continuation;
                        int i10 = c1972MY3jR.label;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c1972MY3jR.label = i10 - Integer.MIN_VALUE;
                        } else {
                            c1972MY3jR = new C1972MY3jR(continuation);
                        }
                    } else {
                        c1972MY3jR = new C1972MY3jR(continuation);
                    }
                    Object obj2 = c1972MY3jR.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i11 = c1972MY3jR.label;
                    if (i11 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        JQAVH jqavh = this.njNibPNp;
                        ChatQueryResult chatQueryResult = (ChatQueryResult) obj;
                        System.currentTimeMillis();
                        if (chatQueryResult instanceof ChatQueryResult.ChatChannels) {
                            List<MPCChatChannel> list = ((ChatQueryResult.ChatChannels) chatQueryResult).channels;
                            c1972MY3jR.label = 1;
                            if (jqavh.emit(list, c1972MY3jR) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(HicDZW hicDZW, Continuation continuation, long j10) {
                super(2, continuation);
                this.$this_transform = hicDZW;
                this.$callbackReceivedAt$inlined = j10;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AAnYcst aAnYcst = new AAnYcst(this.$this_transform, continuation, this.$callbackReceivedAt$inlined);
                aAnYcst.L$0 = obj;
                return aAnYcst;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    JQAVH jqavh = (JQAVH) this.L$0;
                    HicDZW hicDZW = this.$this_transform;
                    MY3jR mY3jR = new MY3jR(jqavh, this.$callbackReceivedAt$inlined);
                    this.label = 1;
                    if (hicDZW.collect(mY3jR, this) == coroutine_suspended) {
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
            public final Object invoke(JQAVH jqavh, Continuation<? super Unit> continuation) {
                return ((AAnYcst) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ BottomRecentsViewController this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(BottomRecentsViewController bottomRecentsViewController, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = bottomRecentsViewController;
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
                    this.label = 1;
                    if (DfHk7.eszJ2B0a(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this.this$0.eImdmIyv();
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(long j10, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$callbackReceivedAt = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BottomRecentsViewController.this.new LNd998w(this.$callbackReceivedAt, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x00d9, code lost:
        
            if (kotlinx.coroutines.HicDZW.dUI84(r9, r4, r8) == r0) goto L24;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                Method dump skipped, instruction units count: 223
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.scanner.fastscan.recents.BottomRecentsViewController.LNd998w.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: net.one97.paytm.scanner.fastscan.recents.BottomRecentsViewController$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1973MY3jR implements Function0 {
            public final /* synthetic */ BottomRecentsViewController njNibPNp;

            public C1973MY3jR(BottomRecentsViewController bottomRecentsViewController) {
                this.njNibPNp = bottomRecentsViewController;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ConstraintLayout constraintLayout;
                LinearLayout linearLayout;
                ViewRecentsBinding viewRecentsBinding = this.njNibPNp.osx7Pl0E;
                if (viewRecentsBinding != null && (linearLayout = viewRecentsBinding.recentsContainer) != null) {
                    linearLayout.setVisibility(0);
                }
                ViewRecentsBinding viewRecentsBinding2 = this.njNibPNp.osx7Pl0E;
                if (viewRecentsBinding2 != null && (constraintLayout = viewRecentsBinding2.recentsLayout) != null) {
                    constraintLayout.setVisibility(0);
                }
                return Unit.INSTANCE;
            }
        }

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BottomRecentsViewController.this.new MY3jR(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:36:0x00a2, code lost:
        
            if (androidx.lifecycle.BcXKTU.eszJ2B0a(r5, r6, r7, r8, r9, r11) == r0) goto L37;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r11.label
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L21
                if (r1 == r3) goto L1d
                if (r1 != r2) goto L15
                kotlin.ResultKt.throwOnFailure(r12)
            L12:
                r10 = r11
                goto Lc4
            L15:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r0)
                throw r12
            L1d:
                kotlin.ResultKt.throwOnFailure(r12)
                goto L3c
            L21:
                kotlin.ResultKt.throwOnFailure(r12)
                net.one97.paytm.scanner.fastscan.recents.BottomRecentsViewController r12 = net.one97.paytm.scanner.fastscan.recents.BottomRecentsViewController.this
                net.one97.paytm.scanner.viewmodel.PaySendWalletViewModel r12 = net.one97.paytm.scanner.fastscan.recents.BottomRecentsViewController.zPJpxWz(r12)
                boolean r12 = r12.getIsQrFound()
                if (r12 == 0) goto La5
                r11.label = r3
                r5 = 1000(0x3e8, double:4.94E-321)
                java.lang.Object r12 = kotlinx.coroutines.VX4rr.aXYSYCVY(r5, r11)
                if (r12 != r0) goto L3c
                r10 = r11
                goto La4
            L3c:
                net.one97.paytm.scanner.fastscan.recents.BottomRecentsViewController r12 = net.one97.paytm.scanner.fastscan.recents.BottomRecentsViewController.this
                net.one97.paytm.scanner.fastscan.AXWzg4r r12 = net.one97.paytm.scanner.fastscan.recents.BottomRecentsViewController.rjljd6i(r12)
                androidx.lifecycle.VI3TfJlk r5 = r12.getLifecycle()
                java.lang.String r12 = "<get-lifecycle>(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r12)
                net.one97.paytm.scanner.fastscan.recents.BottomRecentsViewController r12 = net.one97.paytm.scanner.fastscan.recents.BottomRecentsViewController.this
                androidx.lifecycle.VI3TfJlk$AAnYcst r6 = androidx.lifecycle.VI3TfJlk.AAnYcst.RESUMED
                kotlinx.coroutines.MNBnd r1 = kotlinx.coroutines.Q5YIo.eLbhX59K()
                kotlinx.coroutines.MNBnd r8 = r1.cn2fu()
                kotlin.coroutines.CoroutineContext r1 = r11.get$context()
                boolean r7 = r8.n84TFkA9(r1)
                if (r7 != 0) goto L96
                androidx.lifecycle.VI3TfJlk$AAnYcst r1 = r5.aXYSYCVY()
                androidx.lifecycle.VI3TfJlk$AAnYcst r3 = androidx.lifecycle.VI3TfJlk.AAnYcst.DESTROYED
                if (r1 == r3) goto L90
                androidx.lifecycle.VI3TfJlk$AAnYcst r1 = r5.aXYSYCVY()
                int r1 = r1.compareTo(r6)
                if (r1 < 0) goto L96
                net.one97.paytm.scannpay.databinding.ViewRecentsBinding r0 = net.one97.paytm.scanner.fastscan.recents.BottomRecentsViewController.osx7Pl0E(r12)
                if (r0 == 0) goto L80
                android.widget.LinearLayout r0 = r0.recentsContainer
                if (r0 == 0) goto L80
                r0.setVisibility(r4)
            L80:
                net.one97.paytm.scannpay.databinding.ViewRecentsBinding r12 = net.one97.paytm.scanner.fastscan.recents.BottomRecentsViewController.osx7Pl0E(r12)
                if (r12 == 0) goto L8d
                androidx.constraintlayout.widget.ConstraintLayout r12 = r12.recentsLayout
                if (r12 == 0) goto L8d
                r12.setVisibility(r4)
            L8d:
                kotlin.Unit r12 = kotlin.Unit.INSTANCE
                goto L12
            L90:
                androidx.lifecycle.JmXmcSi r12 = new androidx.lifecycle.JmXmcSi
                r12.<init>()
                throw r12
            L96:
                net.one97.paytm.scanner.fastscan.recents.BottomRecentsViewController$MY3jR$MY3jR r9 = new net.one97.paytm.scanner.fastscan.recents.BottomRecentsViewController$MY3jR$MY3jR
                r9.<init>(r12)
                r11.label = r2
                r10 = r11
                java.lang.Object r12 = androidx.lifecycle.BcXKTU.eszJ2B0a(r5, r6, r7, r8, r9, r10)
                if (r12 != r0) goto Lc4
            La4:
                return r0
            La5:
                r10 = r11
                net.one97.paytm.scanner.fastscan.recents.BottomRecentsViewController r12 = net.one97.paytm.scanner.fastscan.recents.BottomRecentsViewController.this
                net.one97.paytm.scannpay.databinding.ViewRecentsBinding r12 = net.one97.paytm.scanner.fastscan.recents.BottomRecentsViewController.osx7Pl0E(r12)
                if (r12 == 0) goto Lb5
                android.widget.LinearLayout r12 = r12.recentsContainer
                if (r12 == 0) goto Lb5
                r12.setVisibility(r4)
            Lb5:
                net.one97.paytm.scanner.fastscan.recents.BottomRecentsViewController r12 = net.one97.paytm.scanner.fastscan.recents.BottomRecentsViewController.this
                net.one97.paytm.scannpay.databinding.ViewRecentsBinding r12 = net.one97.paytm.scanner.fastscan.recents.BottomRecentsViewController.osx7Pl0E(r12)
                if (r12 == 0) goto Lc4
                androidx.constraintlayout.widget.ConstraintLayout r12 = r12.recentsLayout
                if (r12 == 0) goto Lc4
                r12.setVisibility(r4)
            Lc4:
                kotlin.Unit r12 = kotlin.Unit.INSTANCE
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.scanner.fastscan.recents.BottomRecentsViewController.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ Function3<TextView, String, Continuation<? super Unit>, Object> $onSet;
        final /* synthetic */ int $resId;
        final /* synthetic */ TextView $this_setText;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Function3<TextView, String, Continuation<? super Unit>, Object> $onSet;
            final /* synthetic */ String $text;
            final /* synthetic */ TextView $this_setText;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public MY3jR(TextView textView, String str, Function3<? super TextView, ? super String, ? super Continuation<? super Unit>, ? extends Object> function3, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$this_setText = textView;
                this.$text = str;
                this.$onSet = function3;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.$this_setText, this.$text, this.$onSet, continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                try {
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        TextView textView = this.$this_setText;
                        String str = this.$text;
                        Function3<TextView, String, Continuation<? super Unit>, Object> function3 = this.$onSet;
                        Result.Companion companion = Result.INSTANCE;
                        textView.setText(str);
                        this.label = 1;
                        if (function3.invoke(textView, str, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    Result.m429constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m429constructorimpl(ResultKt.createFailure(th2));
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public N1vNRFSd(int i10, TextView textView, Function3<? super TextView, ? super String, ? super Continuation<? super Unit>, ? extends Object> function3, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$resId = i10;
            this.$this_setText = textView;
            this.$onSet = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BottomRecentsViewController.this.new N1vNRFSd(this.$resId, this.$this_setText, this.$onSet, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                String string = BottomRecentsViewController.this.aXYSYCVY.getString(this.$resId);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                MNBnd mNBndELbhX59K = Q5YIo.eLbhX59K();
                MY3jR mY3jR = new MY3jR(this.$this_setText, string, this.$onSet, null);
                this.label = 1;
                if (kotlinx.coroutines.HicDZW.dUI84(mNBndELbhX59K, mY3jR, this) == coroutine_suspended) {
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
    public static final class RFQ3AA8 implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public RFQ3AA8(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof RNKsLmd) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return this.njNibPNp;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.RNKsLmd
        public final /* synthetic */ void onChanged(Object obj) {
            this.njNibPNp.invoke(obj);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function3 {
        final /* synthetic */ TextView $this_setTextWithVisibility;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(TextView textView, Continuation<? super XbU7b> continuation) {
            super(3, continuation);
            this.$this_setTextWithVisibility = textView;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(TextView textView, String str, Continuation<? super Unit> continuation) {
            return new XbU7b(this.$this_setTextWithVisibility, continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$this_setTextWithVisibility.setVisibility(0);
            return Unit.INSTANCE;
        }
    }

    public BottomRecentsViewController(boolean z10, AXWzg4r fragment, p134eb.MY3jR viewDelegateProvider, p134eb.MY3jR paySendWalletViewModelProvider, Function0 onOpenSearchScreen) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(viewDelegateProvider, "viewDelegateProvider");
        Intrinsics.checkNotNullParameter(paySendWalletViewModelProvider, "paySendWalletViewModelProvider");
        Intrinsics.checkNotNullParameter(onOpenSearchScreen, "onOpenSearchScreen");
        this.eszJ2B0a = z10;
        this.aXYSYCVY = fragment;
        this.eLbhX59K = viewDelegateProvider;
        this.zDWsfFRp = paySendWalletViewModelProvider;
        this.ivfTYNl = onOpenSearchScreen;
        this.dUI84 = RkdvoZ.aXYSYCVY(null, 1, null);
        eTQUrp();
        this.rjljd6i = new ArrayList();
        this.zPJpxWz = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.scanner.fastscan.recents.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BottomRecentsViewController.yxejkub(this.njNibPNp);
            }
        });
    }

    public static final void c1pvtY(BottomRecentsViewController bottomRecentsViewController, View view, int i10, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(view, "view");
        ViewRecentsBinding viewRecentsBindingBind = ViewRecentsBinding.bind(view);
        bottomRecentsViewController.osx7Pl0E = viewRecentsBindingBind;
        Intrinsics.checkNotNullExpressionValue(viewRecentsBindingBind, "also(...)");
        if (viewGroup != null) {
            viewGroup.addView(view, new ViewGroup.LayoutParams(-1, -2));
        }
        bottomRecentsViewController.nyeBEo(viewRecentsBindingBind);
    }

    public static final Unit jdF33N(androidx.lifecycle.RkdvoZ rkdvoZ, BottomRecentsViewController bottomRecentsViewController, Boolean bool) {
        Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(rkdvoZ), Q5YIo.aXYSYCVY(), null, bottomRecentsViewController.new LNd998w(System.currentTimeMillis(), null), 2, null);
        return Unit.INSTANCE;
    }

    public static final Unit mK94T(BottomRecentsViewController bottomRecentsViewController) {
        bottomRecentsViewController.rtsRj().mnnFu();
        return Unit.INSTANCE;
    }

    public static final androidx.lifecycle.Q5YIo yxejkub(BottomRecentsViewController bottomRecentsViewController) {
        return p454op.AAnYcst.zDWsfFRp().getChatChannelViewModel(bottomRecentsViewController.aXYSYCVY.getActivity());
    }

    public final void bsO5Vo() {
        if (this.dUI84.yxejkub()) {
            return;
        }
        this.dUI84.uYRSwDm(Unit.INSTANCE);
    }

    public final void eImdmIyv() {
        LinearLayout linearLayout;
        ConstraintLayout constraintLayout;
        RecyclerView recyclerView;
        if (this.rjljd6i.isEmpty()) {
            rtsRj().mnnFu();
            ViewRecentsBinding viewRecentsBinding = this.osx7Pl0E;
            if (viewRecentsBinding != null && (constraintLayout = viewRecentsBinding.recentsLayout) != null) {
                constraintLayout.setVisibility(8);
            }
            ViewRecentsBinding viewRecentsBinding2 = this.osx7Pl0E;
            if (viewRecentsBinding2 == null || (linearLayout = viewRecentsBinding2.recentsContainer) == null) {
                return;
            }
            linearLayout.setVisibility(8);
            return;
        }
        Cm.AAnYcst aAnYcst = new Cm.AAnYcst(this, false, 2, null);
        this.oZ7qYn = aAnYcst;
        aAnYcst.zPJpxWz(this.rjljd6i);
        ViewRecentsBinding viewRecentsBinding3 = this.osx7Pl0E;
        if (viewRecentsBinding3 != null && (recyclerView = viewRecentsBinding3.soHorizontalRecentRv) != null) {
            recyclerView.setLayoutManager(ivfTYNl(recyclerView, new Function0() { // from class: net.one97.paytm.scanner.fastscan.recents.MY3jR
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BottomRecentsViewController.mK94T(this.njNibPNp);
                }
            }));
            recyclerView.setAdapter(this.oZ7qYn);
        }
        O5Z56VT6 o5z56vt6JAM6dcNA = jAM6dcNA();
        if (o5z56vt6JAM6dcNA != null) {
            Lx1jI.zDWsfFRp(o5z56vt6JAM6dcNA, null, null, new MY3jR(null), 3, null);
        }
        gA0EO();
        net.one97.paytm.scanner.QRHandler.AAnYcst.eszJ2B0a.rtsRj();
    }

    public final void eTQUrp() {
        O5Z56VT6 o5z56vt6JAM6dcNA = jAM6dcNA();
        if (o5z56vt6JAM6dcNA != null) {
            Lx1jI.zDWsfFRp(o5z56vt6JAM6dcNA, null, null, new AAnYcst(null), 3, null);
        }
    }

    public final void fk0tr(TextView textView, int i10, Function3 function3) {
        O5Z56VT6 o5z56vt6JAM6dcNA = jAM6dcNA();
        if (o5z56vt6JAM6dcNA != null) {
            Lx1jI.zDWsfFRp(o5z56vt6JAM6dcNA, Q5YIo.aXYSYCVY(), null, new N1vNRFSd(i10, textView, function3, null), 2, null);
        }
    }

    public final void gA0EO() {
        TextView textView;
        ViewRecentsBinding viewRecentsBinding = this.osx7Pl0E;
        if (viewRecentsBinding == null || (textView = viewRecentsBinding.p2pCpRecentTv) == null) {
            return;
        }
        z3luKc(textView, R.string.chat_powered_recent_scan_title);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [net.one97.paytm.scanner.fastscan.recents.BottomRecentsViewController$LinearLayoutManager$1] */
    public final BottomRecentsViewController$LinearLayoutManager$1 ivfTYNl(RecyclerView recyclerView, final Function0 function0) {
        final Context context = recyclerView.getContext();
        return new LinearLayoutManager(context) { // from class: net.one97.paytm.scanner.fastscan.recents.BottomRecentsViewController$LinearLayoutManager$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.VI3TfJlk
            public void onLayoutCompleted(RecyclerView.IMpOqqn state) {
                super.onLayoutCompleted(state);
                if ((findLastVisibleItemPosition() - findFirstVisibleItemPosition()) + 1 > 0) {
                    function0.invoke();
                }
            }
        };
    }

    public final O5Z56VT6 jAM6dcNA() {
        androidx.lifecycle.RkdvoZ rkdvoZOyaOvpOs = oyaOvpOs();
        if (rkdvoZOyaOvpOs != null) {
            return IMpOqqn.eszJ2B0a(rkdvoZOyaOvpOs);
        }
        return null;
    }

    public final void mTWLV() {
        this.osx7Pl0E = null;
    }

    public final void n84TFkA9() {
        ConstraintLayout constraintLayout;
        ScanViewDelegate scanViewDelegate = (ScanViewDelegate) this.eLbhX59K.get();
        if (scanViewDelegate == null) {
            return;
        }
        if (!this.eszJ2B0a) {
            LinearLayout linearLayoutN84TFkA9 = scanViewDelegate.n84TFkA9();
            if (linearLayoutN84TFkA9 != null) {
                linearLayoutN84TFkA9.setVisibility(0);
            }
            LinearLayout linearLayoutOyaOvpOs = scanViewDelegate.oyaOvpOs();
            if (linearLayoutOyaOvpOs != null) {
                linearLayoutOyaOvpOs.setVisibility(0);
            }
            TextView textViewEImdmIyv = scanViewDelegate.eImdmIyv();
            if (textViewEImdmIyv != null) {
                textViewEImdmIyv.setVisibility(8);
                return;
            }
            return;
        }
        LinearLayout linearLayoutOyaOvpOs2 = scanViewDelegate.oyaOvpOs();
        if (linearLayoutOyaOvpOs2 != null) {
            linearLayoutOyaOvpOs2.setVisibility(8);
        }
        View viewC1pvtY = scanViewDelegate.c1pvtY();
        if (viewC1pvtY != null) {
            viewC1pvtY.setVisibility(8);
        }
        ViewRecentsBinding viewRecentsBinding = this.osx7Pl0E;
        if (viewRecentsBinding == null || (constraintLayout = viewRecentsBinding.recentsLayout) == null) {
            return;
        }
        constraintLayout.setVisibility(8);
    }

    public final void nyeBEo(ViewRecentsBinding viewRecentsBinding) {
        FragmentActivity activity = this.aXYSYCVY.getActivity();
        if (activity == null || !activity.isFinishing()) {
            FragmentActivity activity2 = this.aXYSYCVY.getActivity();
            if (activity2 == null || !activity2.isDestroyed()) {
                if (!this.eszJ2B0a) {
                    rtsRj().nTsRtF9();
                    androidx.lifecycle.RkdvoZ rkdvoZOyaOvpOs = oyaOvpOs();
                    if (rkdvoZOyaOvpOs == null) {
                        return;
                    } else {
                        wtGiK9b(rkdvoZOyaOvpOs);
                    }
                }
                n84TFkA9();
            }
        }
    }

    @Override // net.one97.paytm.scanner.helper.ScanRecentCallbacks
    public void onClick(IJRDataModel model, int i10) {
        Intrinsics.checkNotNullParameter(model, "model");
        QrScanSessionLogger.getInstance().recordTraceOnHawkeye(QrScanSessionLogger.ACTION_RECENTS);
        if (model instanceof MPCChatChannel) {
            MPCChatChannel mPCChatChannel = (MPCChatChannel) model;
            net.one97.paytm.scanner.QRHandler.AAnYcst.eszJ2B0a.jAM6dcNA(mPCChatChannel.customType, i10);
            net.one97.paytm.scanner.utils.AAnYcst aAnYcst = net.one97.paytm.scanner.utils.AAnYcst.eszJ2B0a;
            FragmentActivity fragmentActivityRequireActivity = this.aXYSYCVY.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            aAnYcst.aXYSYCVY(fragmentActivityRequireActivity, mPCChatChannel, new MPCChatSourceTracker("mt_scanAndPay", CJRCommonNetworkCall.VerticalId.SCAN_AND_PAY, null, rtsRj().getDeeplinkMetaMap(), 4, null));
        }
    }

    @Override // net.one97.paytm.scanner.helper.ScanRecentCallbacks
    public void openToMobileSlider() {
        this.ivfTYNl.invoke();
    }

    public final androidx.lifecycle.RkdvoZ oyaOvpOs() {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(this.aXYSYCVY.getViewLifecycleOwner());
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = null;
        }
        return (androidx.lifecycle.RkdvoZ) objM429constructorimpl;
    }

    public final androidx.lifecycle.Q5YIo rJCQt16() {
        Object value = this.zPJpxWz.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (androidx.lifecycle.Q5YIo) value;
    }

    public final PaySendWalletViewModel rtsRj() {
        return (PaySendWalletViewModel) this.zDWsfFRp.get();
    }

    public final void sMxPLer() {
        wcq04.MY3jR mY3jR = new wcq04.MY3jR(this.aXYSYCVY.requireContext());
        int i10 = R.layout.view_recents;
        ScanViewDelegate scanViewDelegate = (ScanViewDelegate) this.eLbhX59K.get();
        mY3jR.eszJ2B0a(i10, scanViewDelegate != null ? scanViewDelegate.n84TFkA9() : null, new wcq04.MY3jR.N1vNRFSd() { // from class: net.one97.paytm.scanner.fastscan.recents.RFQ3AA8
            @Override // wcq04.MY3jR.N1vNRFSd
            public final void pfHToxF(View view, int i11, ViewGroup viewGroup) {
                BottomRecentsViewController.c1pvtY(this.njNibPNp, view, i11, viewGroup);
            }
        });
    }

    public final void wtGiK9b(final androidx.lifecycle.RkdvoZ lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        System.currentTimeMillis();
        rtsRj().getInitRecent().removeObservers(lifecycleOwner);
        rtsRj().getInitRecent().observe(lifecycleOwner, new RFQ3AA8(new Function1() { // from class: net.one97.paytm.scanner.fastscan.recents.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BottomRecentsViewController.jdF33N(lifecycleOwner, this, (Boolean) obj);
            }
        }));
    }

    public final void z3luKc(TextView textView, int i10) {
        textView.setVisibility(8);
        fk0tr(textView, i10, new XbU7b(textView, null));
    }
}
