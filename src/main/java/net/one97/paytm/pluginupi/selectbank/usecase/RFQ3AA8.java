package net.one97.paytm.pluginupi.selectbank.usecase;

import android.content.Context;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.channels.H8UuVVi;
import kotlinx.coroutines.channels.JmXmcSi;
import kotlinx.coroutines.channels.Lx1jI;
import kotlinx.coroutines.flow.HicDZW;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.repository.JQAVH;
import p776zk.AccountProviderDto;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class RFQ3AA8 {
    public final Ak.MY3jR aXYSYCVY;
    public final String eLbhX59K;
    public final Context eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: renamed from: net.one97.paytm.pluginupi.selectbank.usecase.RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1891MY3jR implements JQAVH {
            public final /* synthetic */ JmXmcSi aXYSYCVY;
            public final /* synthetic */ net.one97.paytm.pluginupi.common.network.N1vNRFSd eLbhX59K;
            public final /* synthetic */ RFQ3AA8 eszJ2B0a;

            public C1891MY3jR(RFQ3AA8 rfq3aa8, JmXmcSi jmXmcSi, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
                this.eszJ2B0a = rfq3aa8;
                this.aXYSYCVY = jmXmcSi;
                this.eLbhX59K = n1vNRFSd;
            }

            @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
            public void eszJ2B0a(SFMiYa sFMiYa) {
                String str;
                if (sFMiYa != null && (sFMiYa instanceof AccountProviderDto)) {
                    AccountProviderDto accountProviderDto = (AccountProviderDto) sFMiYa;
                    if (StringsKt.equals("success", accountProviderDto.getStatus(), true) && accountProviderDto.getRespDetails() != null) {
                        Dk.AAnYcst aAnYcst = Dk.AAnYcst.eszJ2B0a;
                        Context context = this.eszJ2B0a.eszJ2B0a;
                        String status = accountProviderDto.getStatus();
                        String responseCode = accountProviderDto.getResponseCode();
                        List<net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR> list = accountProviderDto.getRespDetails().topProviders;
                        int size = list != null ? list.size() : 0;
                        List<net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR> list2 = accountProviderDto.getRespDetails().providers;
                        aAnYcst.zDWsfFRp(context, "event: api onSuccess case || action: sending response || data:: status: " + status + "; code: " + responseCode + "; totalTopBanks: " + size + "; totalOtherBanks: " + (list2 != null ? Integer.valueOf(list2.size()) : null));
                        List<net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR> list3 = accountProviderDto.getRespDetails().topProviders;
                        if (list3 != null) {
                            Iterator<T> it2 = list3.iterator();
                            while (it2.hasNext()) {
                                ((net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR) it2.next()).isTopBank = true;
                            }
                        }
                        Lx1jI.rjljd6i(this.aXYSYCVY.eLbhX59K(new net.one97.paytm.pluginupi.common.network.JQAVH.RFQ3AA8(sFMiYa)));
                        return;
                    }
                }
                String str2 = "response.isNull : " + (sFMiYa == null) + ";";
                if (sFMiYa instanceof AccountProviderDto) {
                    AccountProviderDto accountProviderDto2 = (AccountProviderDto) sFMiYa;
                    str = " response.isAccountProviderDto = true; status: " + accountProviderDto2.getStatus() + "; code: " + accountProviderDto2.getResponseCode() + " response.respDetails.isNull: " + (accountProviderDto2.getRespDetails() == null);
                } else {
                    str = " response.isAccountProviderDto = false";
                }
                Dk.AAnYcst aAnYcst2 = Dk.AAnYcst.eszJ2B0a;
                Context context2 = this.eszJ2B0a.eszJ2B0a;
                aAnYcst2.zDWsfFRp(context2, "event: api onSuccess case, but check failed || action: sending default error || data:: message: " + (str2 + str));
                Lx1jI.rjljd6i(this.aXYSYCVY.eLbhX59K(new net.one97.paytm.pluginupi.common.network.JQAVH.MY3jR(this.eLbhX59K, null)));
            }

            @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
            public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
                if (n1vNRFSd != null) {
                    Dk.AAnYcst.eszJ2B0a.zDWsfFRp(this.eszJ2B0a.eszJ2B0a, "event: api onError case || action: sending error || data:: message: " + n1vNRFSd.getMessage());
                    Lx1jI.rjljd6i(this.aXYSYCVY.eLbhX59K(new net.one97.paytm.pluginupi.common.network.JQAVH.MY3jR(n1vNRFSd, null)));
                    return;
                }
                Dk.AAnYcst.eszJ2B0a.zDWsfFRp(this.eszJ2B0a.eszJ2B0a, "event: api onError case, error is null || action: sending default error || data:: message: " + this.eLbhX59K.getMessage());
                Lx1jI.rjljd6i(this.aXYSYCVY.eLbhX59K(new net.one97.paytm.pluginupi.common.network.JQAVH.MY3jR(this.eLbhX59K, null)));
            }
        }

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(JmXmcSi jmXmcSi) {
            H8UuVVi.MY3jR.eszJ2B0a(jmXmcSi.getChannel(), null, 1, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(JmXmcSi jmXmcSi) {
            H8UuVVi.MY3jR.eszJ2B0a(jmXmcSi.getChannel(), null, 1, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            MY3jR mY3jR = RFQ3AA8.this.new MY3jR(continuation);
            mY3jR.L$0 = obj;
            return mY3jR;
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x007c, code lost:
        
            if (kotlinx.coroutines.channels.O5Z56VT6.aXYSYCVY(r12, r5, r11) == r0) goto L26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x00ca, code lost:
        
            if (kotlinx.coroutines.channels.O5Z56VT6.aXYSYCVY(r3, r12, r11) == r0) goto L26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x00cc, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                Method dump skipped, instruction units count: 211
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.pluginupi.selectbank.usecase.RFQ3AA8.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(JmXmcSi jmXmcSi, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(jmXmcSi, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public RFQ3AA8(Context context, Ak.MY3jR upiPluginSelectBankRepository, String screenName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(upiPluginSelectBankRepository, "upiPluginSelectBankRepository");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.eszJ2B0a = context;
        this.aXYSYCVY = upiPluginSelectBankRepository;
        this.eLbhX59K = screenName;
    }

    public final boolean dUI84(String str, List list) {
        if (str == null || list.isEmpty()) {
            return false;
        }
        return list.contains(StringsKt.takeLast(str, 2));
    }

    public final HicDZW ivfTYNl() {
        return kotlinx.coroutines.flow.Lx1jI.ivfTYNl(new MY3jR(null));
    }

    public final boolean osx7Pl0E() {
        String strGOqrBax = p497q7.LNd998w.gOqrBax(this.eszJ2B0a);
        List listPfHToxF = UpiGTMLoader.pv6OM().pfHToxF("upi_plugin_sms_ifsc_popular_bank_user_id_suffix", CollectionsKt.emptyList());
        Intrinsics.checkNotNullExpressionValue(listPfHToxF, "getJsonArrayFromGTM(...)");
        return dUI84(strGOqrBax, listPfHToxF);
    }

    public final List zDWsfFRp() {
        return net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().wtGiK9b(this.eszJ2B0a);
    }
}
