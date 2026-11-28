package p773zh;

import Mg.PaymentHistoryTransactionItems;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.KpPYc30;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.ArrayList;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.CWlPQz9u;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.ItX6BnZf;
import kotlinx.coroutines.flow.Lx1jI;
import net.one97.paytm.passbook.uthdetails.TransactionDetailsV2Activity;
import net.one97.paytm.passbook.uthlisting.ui.TransactionHistoryViewModel;
import net.one97.paytm.passbook.utility.BgOcqi;
import net.one97.paytm.passbook.utility.CuakH3s9;
import net.one97.paytm.passbook.utility.GTMLoader;
import net.one97.paytm.passbook.utility.JQAVH;
import net.one97.paytm.passbook.utility.NUIvmoc;
import net.one97.paytm.passbook.utility.RNKsLmd;
import p497q7.VVpVRy;
import p524r4.HicDZW;
import p744yh.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class RFQ3AA8 {
    public static final int osx7Pl0E = 8;
    public final TransactionHistoryViewModel aXYSYCVY;
    public final Context eLbhX59K;
    public final int eszJ2B0a;
    public final CWlPQz9u ivfTYNl;
    public final ItX6BnZf zDWsfFRp;

    public RFQ3AA8(int i10, TransactionHistoryViewModel transactionHistoryViewModel, Context context) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = transactionHistoryViewModel;
        this.eLbhX59K = context;
        ItX6BnZf itX6BnZfEszJ2B0a = FsJiNjAN.eszJ2B0a(new AAnYcst(false, null, Integer.valueOf(i10), CollectionsKt.emptyList()));
        this.zDWsfFRp = itX6BnZfEszJ2B0a;
        this.ivfTYNl = Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a);
    }

    public static final Unit oZ7qYn(RFQ3AA8 rfq3aa8, AAnYcst state) {
        Object value;
        Intrinsics.checkNotNullParameter(state, "state");
        ItX6BnZf itX6BnZf = rfq3aa8.zDWsfFRp;
        do {
            value = itX6BnZf.getValue();
        } while (!itX6BnZf.compareAndSet(value, AAnYcst.aXYSYCVY((AAnYcst) value, state.osx7Pl0E(), state.zDWsfFRp(), null, state.ivfTYNl(), 4, null)));
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void zPJpxWz(RFQ3AA8 rfq3aa8, String str, ArrayList arrayList, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            arrayList = null;
        }
        rfq3aa8.rjljd6i(str, arrayList);
    }

    public final Intent aXYSYCVY(Context context, PaymentHistoryTransactionItems paymentHistoryTransactionItems) {
        Intent intent = new Intent(context, (Class<?>) TransactionDetailsV2Activity.class);
        intent.addFlags(67108864);
        if (context != null) {
            intent.putExtra(CJRConstants.PASS_IS_CACHE_CHECK_DETAIL_KEY, RNKsLmd.eszJ2B0a.sMxPLer(context));
        }
        TransactionDetailsV2Activity.INSTANCE.eszJ2B0a(paymentHistoryTransactionItems, intent, null, "uth_listing");
        return intent;
    }

    public final void dUI84() {
        Object value;
        TransactionHistoryViewModel transactionHistoryViewModel = this.aXYSYCVY;
        String strZDWsfFRp = VVpVRy.zDWsfFRp(this.eLbhX59K);
        if (strZDWsfFRp == null) {
            strZDWsfFRp = "";
        }
        transactionHistoryViewModel.o8XBpFs(strZDWsfFRp);
        TransactionHistoryViewModel transactionHistoryViewModel2 = this.aXYSYCVY;
        String strUTIfLNK0 = NUIvmoc.uTIfLNK0(this.eLbhX59K);
        transactionHistoryViewModel2.uGNMI(strUTIfLNK0 != null ? strUTIfLNK0 : "");
        boolean zEGN7m5 = p497q7.Lx1jI.eGN7m5(this.eLbhX59K);
        ItX6BnZf itX6BnZf = this.zDWsfFRp;
        do {
            value = itX6BnZf.getValue();
        } while (!itX6BnZf.compareAndSet(value, AAnYcst.aXYSYCVY((AAnYcst) value, true, null, null, null, 6, null)));
        this.aXYSYCVY.lRish(zEGN7m5, MapsKt.hashMapOf(TuplesKt.to(HicDZW.KEY_TXN_CATEGORY, GTMLoader.eszJ2B0a.pIeOLUO0())), this.eszJ2B0a, new Function1() { // from class: zh.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RFQ3AA8.oZ7qYn(this.njNibPNp, (p744yh.AAnYcst) obj);
            }
        });
    }

    public final void eLbhX59K(int i10, p744yh.RFQ3AA8 item) {
        Intrinsics.checkNotNullParameter(item, "item");
        PaymentHistoryTransactionItems paymentHistoryTransactionItemsRGuJugJ = this.aXYSYCVY.rGuJugJ(item);
        if (paymentHistoryTransactionItemsRGuJugJ == null) {
            paymentHistoryTransactionItemsRGuJugJ = this.aXYSYCVY.aaT6EaG(i10);
        }
        ivfTYNl(i10, paymentHistoryTransactionItemsRGuJugJ);
    }

    public final void ivfTYNl(int i10, PaymentHistoryTransactionItems paymentHistoryTransactionItems) {
        osx7Pl0E(i10, paymentHistoryTransactionItems);
    }

    public final void osx7Pl0E(int i10, PaymentHistoryTransactionItems paymentHistoryTransactionItems) {
        try {
            if (p497q7.Lx1jI.eGN7m5(this.eLbhX59K)) {
                this.eLbhX59K.startActivity(paymentHistoryTransactionItems != null ? aXYSYCVY(this.eLbhX59K, paymentHistoryTransactionItems) : null);
                rjljd6i("passbook_entry_clicked", CollectionsKt.arrayListOf(String.valueOf(i10 + 1)));
            } else {
                JQAVH jqavh = JQAVH.rtsRj;
                Context context = this.eLbhX59K;
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                jqavh.xAtQNfA((FragmentActivity) context);
            }
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
        }
    }

    public final void rjljd6i(String action, ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(action, "action");
        CuakH3s9.eszJ2B0a.eszJ2B0a(this.eLbhX59K, "receive_money", action, arrayList, null, "mt_p2p_receive_money", (64 & 64) != 0 ? BgOcqi.eszJ2B0a.ivfTYNl().value : null);
    }

    public final CWlPQz9u zDWsfFRp() {
        return this.ivfTYNl;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RFQ3AA8(int i10, FragmentActivity viewModelStoreOwner) {
        this(i10, (TransactionHistoryViewModel) new KpPYc30(viewModelStoreOwner, new LNd998w(viewModelStoreOwner)).eszJ2B0a(TransactionHistoryViewModel.class), viewModelStoreOwner);
        Intrinsics.checkNotNullParameter(viewModelStoreOwner, "viewModelStoreOwner");
    }
}
