package Zk;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.postpaymentsdk.model.PostPaymentTransactionUIDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class JQAVH {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends JQAVH {
        public static final AAnYcst eszJ2B0a = new AAnYcst();

        public AAnYcst() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends JQAVH {
        public final PostPaymentTransactionUIDataModel eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(PostPaymentTransactionUIDataModel uiData) {
            super(null);
            Intrinsics.checkNotNullParameter(uiData, "uiData");
            this.eszJ2B0a = uiData;
        }

        public final PostPaymentTransactionUIDataModel eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    public /* synthetic */ JQAVH(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public JQAVH() {
    }
}
