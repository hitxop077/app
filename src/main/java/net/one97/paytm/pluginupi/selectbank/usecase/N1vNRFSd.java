package net.one97.paytm.pluginupi.selectbank.usecase;

import android.content.Context;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.channels.H8UuVVi;
import kotlinx.coroutines.channels.JmXmcSi;
import kotlinx.coroutines.channels.Lx1jI;
import kotlinx.coroutines.channels.O5Z56VT6;
import kotlinx.coroutines.flow.HicDZW;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.repository.JQAVH;
import net.one97.paytm.pluginupi.selectbank.data.models.IfscResponseV2;
import p746yj.Qq2TyU2J;
import p776zk.UpiPluginIfscDetailsDto;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class N1vNRFSd {
    public final Ak.MY3jR aXYSYCVY;
    public final String eLbhX59K;
    public final Context eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ String $ifsc;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements JQAVH {
            public final /* synthetic */ JmXmcSi aXYSYCVY;
            public final /* synthetic */ net.one97.paytm.pluginupi.common.network.N1vNRFSd eLbhX59K;
            public final /* synthetic */ N1vNRFSd eszJ2B0a;

            public MY3jR(N1vNRFSd n1vNRFSd, JmXmcSi jmXmcSi, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd2) {
                this.eszJ2B0a = n1vNRFSd;
                this.aXYSYCVY = jmXmcSi;
                this.eLbhX59K = n1vNRFSd2;
            }

            @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
            public void eszJ2B0a(SFMiYa sFMiYa) {
                if (sFMiYa != null && (sFMiYa instanceof IfscResponseV2)) {
                    IfscResponseV2 ifscResponseV2 = (IfscResponseV2) sFMiYa;
                    if (StringsKt.equals("success", ifscResponseV2.getStatus(), true) && ifscResponseV2.getResult() != null) {
                        this.eszJ2B0a.osx7Pl0E("valid");
                        Lx1jI.rjljd6i(this.aXYSYCVY.eLbhX59K(new net.one97.paytm.pluginupi.common.network.JQAVH.RFQ3AA8(net.one97.paytm.pluginupi.selectbank.data.models.LNd998w.eszJ2B0a(ifscResponseV2))));
                        return;
                    }
                }
                this.eszJ2B0a.osx7Pl0E("invalid");
                Lx1jI.rjljd6i(this.aXYSYCVY.eLbhX59K(new net.one97.paytm.pluginupi.common.network.JQAVH.MY3jR(this.eLbhX59K, null)));
            }

            @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
            public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
                this.eszJ2B0a.osx7Pl0E("invalid");
                if (n1vNRFSd != null) {
                    Lx1jI.rjljd6i(this.aXYSYCVY.eLbhX59K(new net.one97.paytm.pluginupi.common.network.JQAVH.MY3jR(n1vNRFSd, null)));
                } else {
                    Lx1jI.rjljd6i(this.aXYSYCVY.eLbhX59K(new net.one97.paytm.pluginupi.common.network.JQAVH.MY3jR(this.eLbhX59K, null)));
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String str, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$ifsc = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(JmXmcSi jmXmcSi) {
            H8UuVVi.MY3jR.eszJ2B0a(jmXmcSi.getChannel(), null, 1, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = N1vNRFSd.this.new AAnYcst(this.$ifsc, continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            final JmXmcSi jmXmcSi;
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                jmXmcSi = (JmXmcSi) this.L$0;
                net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd2 = new net.one97.paytm.pluginupi.common.network.N1vNRFSd("Something went wrong, please try again after some time");
                try {
                    jmXmcSi.eLbhX59K(new net.one97.paytm.pluginupi.common.network.JQAVH.AAnYcst(null));
                    N1vNRFSd.this.aXYSYCVY.ivfTYNl(new MY3jR(N1vNRFSd.this, jmXmcSi, n1vNRFSd2), this.$ifsc, N1vNRFSd.this.eLbhX59K, N1vNRFSd.this.eLbhX59K);
                    Function0 function0 = new Function0() { // from class: net.one97.paytm.pluginupi.selectbank.usecase.XbU7b
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return N1vNRFSd.AAnYcst.invokeSuspend$lambda$0(jmXmcSi);
                        }
                    };
                    this.L$0 = jmXmcSi;
                    this.L$1 = n1vNRFSd2;
                    this.label = 1;
                    if (O5Z56VT6.aXYSYCVY(jmXmcSi, function0, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } catch (Exception unused) {
                    n1vNRFSd = n1vNRFSd2;
                    N1vNRFSd.this.osx7Pl0E("invalid");
                    Lx1jI.rjljd6i(jmXmcSi.eLbhX59K(new net.one97.paytm.pluginupi.common.network.JQAVH.MY3jR(n1vNRFSd, null)));
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n1vNRFSd = (net.one97.paytm.pluginupi.common.network.N1vNRFSd) this.L$1;
                jmXmcSi = (JmXmcSi) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Exception unused2) {
                    N1vNRFSd.this.osx7Pl0E("invalid");
                    Lx1jI.rjljd6i(jmXmcSi.eLbhX59K(new net.one97.paytm.pluginupi.common.network.JQAVH.MY3jR(n1vNRFSd, null)));
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(JmXmcSi jmXmcSi, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(jmXmcSi, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ String $ifsc;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: renamed from: net.one97.paytm.pluginupi.selectbank.usecase.N1vNRFSd$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1890MY3jR implements JQAVH {
            public final /* synthetic */ JmXmcSi aXYSYCVY;
            public final /* synthetic */ net.one97.paytm.pluginupi.common.network.N1vNRFSd eLbhX59K;
            public final /* synthetic */ N1vNRFSd eszJ2B0a;

            public C1890MY3jR(N1vNRFSd n1vNRFSd, JmXmcSi jmXmcSi, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd2) {
                this.eszJ2B0a = n1vNRFSd;
                this.aXYSYCVY = jmXmcSi;
                this.eLbhX59K = n1vNRFSd2;
            }

            @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
            public void eszJ2B0a(SFMiYa sFMiYa) {
                if (sFMiYa != null && (sFMiYa instanceof UpiPluginIfscDetailsDto)) {
                    UpiPluginIfscDetailsDto upiPluginIfscDetailsDto = (UpiPluginIfscDetailsDto) sFMiYa;
                    if (StringsKt.equals("success", upiPluginIfscDetailsDto.getStatusCode(), true) && upiPluginIfscDetailsDto.getResponse() != null) {
                        this.eszJ2B0a.osx7Pl0E("valid");
                        Lx1jI.rjljd6i(this.aXYSYCVY.eLbhX59K(new net.one97.paytm.pluginupi.common.network.JQAVH.RFQ3AA8(sFMiYa)));
                        return;
                    }
                }
                this.eszJ2B0a.osx7Pl0E("invalid");
                Lx1jI.rjljd6i(this.aXYSYCVY.eLbhX59K(new net.one97.paytm.pluginupi.common.network.JQAVH.MY3jR(this.eLbhX59K, null)));
            }

            @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
            public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
                this.eszJ2B0a.osx7Pl0E("invalid");
                if (n1vNRFSd != null) {
                    Lx1jI.rjljd6i(this.aXYSYCVY.eLbhX59K(new net.one97.paytm.pluginupi.common.network.JQAVH.MY3jR(n1vNRFSd, null)));
                } else {
                    Lx1jI.rjljd6i(this.aXYSYCVY.eLbhX59K(new net.one97.paytm.pluginupi.common.network.JQAVH.MY3jR(this.eLbhX59K, null)));
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String str, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$ifsc = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(JmXmcSi jmXmcSi) {
            H8UuVVi.MY3jR.eszJ2B0a(jmXmcSi.getChannel(), null, 1, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            MY3jR mY3jR = N1vNRFSd.this.new MY3jR(this.$ifsc, continuation);
            mY3jR.L$0 = obj;
            return mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            final JmXmcSi jmXmcSi;
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                jmXmcSi = (JmXmcSi) this.L$0;
                net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd2 = new net.one97.paytm.pluginupi.common.network.N1vNRFSd("Something went wrong, please try again after some time");
                try {
                    jmXmcSi.eLbhX59K(new net.one97.paytm.pluginupi.common.network.JQAVH.AAnYcst(null));
                    N1vNRFSd.this.aXYSYCVY.zDWsfFRp(new C1890MY3jR(N1vNRFSd.this, jmXmcSi, n1vNRFSd2), this.$ifsc, N1vNRFSd.this.eLbhX59K, N1vNRFSd.this.eLbhX59K);
                    Function0 function0 = new Function0() { // from class: net.one97.paytm.pluginupi.selectbank.usecase.LNd998w
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return N1vNRFSd.MY3jR.invokeSuspend$lambda$0(jmXmcSi);
                        }
                    };
                    this.L$0 = jmXmcSi;
                    this.L$1 = n1vNRFSd2;
                    this.label = 1;
                    if (O5Z56VT6.aXYSYCVY(jmXmcSi, function0, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } catch (Exception unused) {
                    n1vNRFSd = n1vNRFSd2;
                    N1vNRFSd.this.osx7Pl0E("invalid");
                    Lx1jI.rjljd6i(jmXmcSi.eLbhX59K(new net.one97.paytm.pluginupi.common.network.JQAVH.MY3jR(n1vNRFSd, null)));
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n1vNRFSd = (net.one97.paytm.pluginupi.common.network.N1vNRFSd) this.L$1;
                jmXmcSi = (JmXmcSi) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Exception unused2) {
                    N1vNRFSd.this.osx7Pl0E("invalid");
                    Lx1jI.rjljd6i(jmXmcSi.eLbhX59K(new net.one97.paytm.pluginupi.common.network.JQAVH.MY3jR(n1vNRFSd, null)));
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(JmXmcSi jmXmcSi, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(jmXmcSi, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public N1vNRFSd(Context context, Ak.MY3jR upiPluginSelectBankRepository, String screenName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(upiPluginSelectBankRepository, "upiPluginSelectBankRepository");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.eszJ2B0a = context;
        this.aXYSYCVY = upiPluginSelectBankRepository;
        this.eLbhX59K = screenName;
    }

    public final HicDZW ivfTYNl(String ifsc) {
        Intrinsics.checkNotNullParameter(ifsc, "ifsc");
        return kotlinx.coroutines.flow.Lx1jI.ivfTYNl(new AAnYcst(ifsc, null));
    }

    public final void osx7Pl0E(String str) {
        if (Dk.MY3jR.eszJ2B0a.qLLw0g()) {
            Qq2TyU2J.eszJ2B0a(this.eszJ2B0a, "to_bank", "ifsc_validated", str, "", "/mt_p2p_bank_ifsc", "");
        }
    }

    public final HicDZW zDWsfFRp(String ifsc) {
        Intrinsics.checkNotNullParameter(ifsc, "ifsc");
        return kotlinx.coroutines.flow.Lx1jI.ivfTYNl(new MY3jR(ifsc, null));
    }
}
