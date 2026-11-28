package net.one97.paytm.wallet;

import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p563se.N1vNRFSd;
import p563se.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR {
    public static boolean ivfTYNl;
    public static IDClkQ0 zDWsfFRp;
    public static final MY3jR eszJ2B0a = new MY3jR();
    public static final QLaNltKD aXYSYCVY = YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY().plus(S104V.aXYSYCVY(null, 1, null)));
    public static final Set eLbhX59K = SetsKt.setOf((Object[]) new String[]{"p2m_cashier_paying_label", "rs", "uni_p2m_amount", "p2m_add_description", "p2m_description_mandatory_msg", "p2m_pay_from_label", "p2m_add_via_cards", "p2m_add_new_bank_account", "pay", "inactive_merchant_dummy_text", "inactive_merchant_subtitle_text", "inactive_merchant_cta_text", "checking_bank_verified_name", "p2m_description_label", "tb_flash_off", "fetching_balance", "paymnt_bank_forgot_passcode", PaymentBankConstants.ACTION_ENTER_PASSCODE, "incorrect_password", "pay_securely", "add_pay_label_with_amount", "linked_fd_title_text", "paytm_payment_bank_account", "upi_lite_not_binded", "send_money", "mt_to", "from", "mt_rupee_hint", "mt_amount_hint_0", "money_transfer_add_message", SDKConstants.GA_CHECK_BALANCE_ACTION, "mt_add_bank_title", "mt_add_bank_message", "upi_bank_acc_no_format_without_ac", "upi_pay_securely", "you_are_paying", "mt_pay_from_bottom_card", "mt_current_account", "mt_v4_from", "mt_fetching_account_details", "mt_checking_bank_verified_name_hint", "please_wait", "upi_bank_acc_no_unformatted", "upi_pay", "pay_cta_text", "p2m_check_balance", "paytm_postpaid", "upi_wallet", "p2m_available_for_gv", "balance_without_format_v2", "paytm_baln", "p2m_available_for_wallet", "p2m_available_for_baln", "paytm_wallet", "available_payable_balance", "paytm_text", "paytm_security_shield_title", "paytm_security_shield_off_subtitle", "securityShieldActivate", "home_button_desc", "home_policy_text", "jr_home_Country_Label", "home_version_desc", "description_home_chat_with_number"});
    public static final int osx7Pl0E = 8;

    /* JADX INFO: renamed from: net.one97.paytm.wallet.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2111MY3jR extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: net.one97.paytm.wallet.MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C2112MY3jR extends SuspendLambda implements Function2 {
            int label;

            public C2112MY3jR(Continuation<? super C2112MY3jR> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C2112MY3jR(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws ExecutionException, InterruptedException {
                CompletableFuture completableFutureDUI84;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                long jCurrentTimeMillis = System.currentTimeMillis();
                N1vNRFSd n1vNRFSdZDWsfFRp = MY3jR.eszJ2B0a.zDWsfFRp();
                if (n1vNRFSdZDWsfFRp != null && (completableFutureDUI84 = n1vNRFSdZDWsfFRp.dUI84((String[]) MY3jR.eLbhX59K.toArray(new String[0]))) != null) {
                    completableFutureDUI84.get();
                }
                return Boxing.boxLong(System.currentTimeMillis() - jCurrentTimeMillis);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Long> continuation) {
                return ((C2112MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public C2111MY3jR(Continuation<? super C2111MY3jR> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C2111MY3jR c2111MY3jR = new C2111MY3jR(continuation);
            c2111MY3jR.L$0 = obj;
            return c2111MY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            QLaNltKD qLaNltKD = (QLaNltKD) this.L$0;
            MY3jR mY3jR = MY3jR.eszJ2B0a;
            try {
                Lx1jI.aXYSYCVY(qLaNltKD, null, null, new C2112MY3jR(null), 3, null);
                MY3jR.ivfTYNl = true;
            } catch (Throwable th2) {
                try {
                    th2.getMessage();
                    MY3jR.ivfTYNl = false;
                } catch (Throwable th3) {
                    MY3jR mY3jR2 = MY3jR.eszJ2B0a;
                    throw th3;
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C2111MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final void ivfTYNl() {
        if (ivfTYNl) {
            return;
        }
        IDClkQ0 iDClkQ0 = zDWsfFRp;
        if (iDClkQ0 == null || !iDClkQ0.isActive()) {
            zDWsfFRp = Lx1jI.zDWsfFRp(aXYSYCVY, null, null, new C2111MY3jR(null), 3, null);
        }
    }

    public final N1vNRFSd zDWsfFRp() {
        return W7Cnq5.eszJ2B0a();
    }
}
