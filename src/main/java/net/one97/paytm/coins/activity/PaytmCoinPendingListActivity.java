package net.one97.paytm.coins.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.RNKsLmd;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.coins.viewmodel.PaytmCoinsViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u0019\u0010\f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001b\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001a\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010&\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010%R\u0016\u0010(\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\t\u0010'¨\u0006)"}, d2 = {"Lnet/one97/paytm/coins/activity/PaytmCoinPendingListActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "Lnet/one97/paytm/coins/adapter/MY3jR$MY3jR;", "Lcom/google/android/material/appbar/AppBarLayout$N1vNRFSd;", "<init>", "()V", "", "getData", "initViews", "gmzPK", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Context;", "newBase", "attachBaseContext", "(Landroid/content/Context;)V", "", "position", "Lvc/N1vNRFSd;", "transaction", "n84TFkA9", "(ILvc/N1vNRFSd;)V", "Lcom/google/android/material/appbar/AppBarLayout;", "appBarLayout", "verticalOffset", "onOffsetChanged", "(Lcom/google/android/material/appbar/AppBarLayout;I)V", "", "vo5p9AUA", "()Ljava/lang/String;", "Lnet/one97/paytm/coins/viewmodel/PaytmCoinsViewModel;", "njNibPNp", "Lnet/one97/paytm/coins/viewmodel/PaytmCoinsViewModel;", "viewModel", "Lnet/one97/paytm/coins/adapter/MY3jR;", "Lnet/one97/paytm/coins/adapter/MY3jR;", "adapter", "Ljava/lang/String;", "pendingPoints", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmCoinPendingListActivity extends PaytmActivity implements net.one97.paytm.coins.adapter.MY3jR.InterfaceC1604MY3jR, AppBarLayout.N1vNRFSd {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public String pendingPoints;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public PaytmCoinsViewModel viewModel;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public net.one97.paytm.coins.adapter.MY3jR adapter;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public AAnYcst(Function1 function) {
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
    public static final class MY3jR extends p682wc.AAnYcst {
        public final /* synthetic */ PaytmCoinPendingListActivity ivfTYNl;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(LinearLayoutManager linearLayoutManager, PaytmCoinPendingListActivity paytmCoinPendingListActivity) {
            super(linearLayoutManager);
            this.ivfTYNl = paytmCoinPendingListActivity;
        }

        @Override // p682wc.AAnYcst
        public void eszJ2B0a(int i10) {
            PaytmCoinsViewModel paytmCoinsViewModel = this.ivfTYNl.viewModel;
            net.one97.paytm.coins.adapter.MY3jR mY3jR = null;
            if (paytmCoinsViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paytmCoinsViewModel = null;
            }
            if (paytmCoinsViewModel.getIsNextMore()) {
                PaytmCoinsViewModel paytmCoinsViewModel2 = this.ivfTYNl.viewModel;
                if (paytmCoinsViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    paytmCoinsViewModel2 = null;
                }
                if (paytmCoinsViewModel2.getIsLoadMoreCalled()) {
                    return;
                }
                PaytmCoinsViewModel paytmCoinsViewModel3 = this.ivfTYNl.viewModel;
                if (paytmCoinsViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    paytmCoinsViewModel3 = null;
                }
                paytmCoinsViewModel3.eeGvX4e(true);
                if (!p497q7.Lx1jI.eGN7m5(net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().getApplicationContext())) {
                    net.one97.paytm.coins.adapter.MY3jR mY3jR2 = this.ivfTYNl.adapter;
                    if (mY3jR2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    } else {
                        mY3jR = mY3jR2;
                    }
                    mY3jR.rjljd6i(false);
                    return;
                }
                PaytmCoinsViewModel paytmCoinsViewModel4 = this.ivfTYNl.viewModel;
                if (paytmCoinsViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    paytmCoinsViewModel4 = null;
                }
                paytmCoinsViewModel4.bbHLTg0();
                net.one97.paytm.coins.adapter.MY3jR mY3jR3 = this.ivfTYNl.adapter;
                if (mY3jR3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                } else {
                    mY3jR = mY3jR3;
                }
                mY3jR.rjljd6i(true);
            }
        }
    }

    public static final void fdmP9GD(PaytmCoinPendingListActivity paytmCoinPendingListActivity, Object it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        net.one97.paytm.coins.adapter.MY3jR mY3jR = paytmCoinPendingListActivity.adapter;
        net.one97.paytm.coins.adapter.MY3jR mY3jR2 = null;
        if (mY3jR == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            mY3jR = null;
        }
        mY3jR.rjljd6i(false);
        Object second = ((Triple) it2).getSecond();
        Intrinsics.checkNotNull(second, "null cannot be cast to non-null type java.util.ArrayList<net.one97.paytm.coins.model.LoyaltyModel>");
        ArrayList arrayList = (ArrayList) second;
        if (arrayList.isEmpty()) {
            return;
        }
        net.one97.paytm.coins.adapter.MY3jR mY3jR3 = paytmCoinPendingListActivity.adapter;
        if (mY3jR3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            mY3jR2 = mY3jR3;
        }
        mY3jR2.updateData(arrayList);
    }

    private final void getData() {
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("loyalty_model_key_list") : null;
        if (stringExtra != null) {
            Object objFromJson = new Gson().fromJson(stringExtra, new TypeToken<ArrayList<p653vc.N1vNRFSd>>() { // from class: net.one97.paytm.coins.activity.PaytmCoinPendingListActivity$getData$1$token$1
            }.getType());
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            ArrayList arrayList = (ArrayList) objFromJson;
            Intent intent2 = getIntent();
            Boolean boolValueOf = intent2 != null ? Boolean.valueOf(intent2.getBooleanExtra("isNextForPending", false)) : null;
            Intent intent3 = getIntent();
            Long lValueOf = intent3 != null ? Long.valueOf(intent3.getLongExtra("before_time", 0L)) : null;
            PaytmCoinsViewModel paytmCoinsViewModel = this.viewModel;
            if (paytmCoinsViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paytmCoinsViewModel = null;
            }
            paytmCoinsViewModel.o8XBpFs(arrayList, boolValueOf, lValueOf, vo5p9AUA());
        }
        Intent intent4 = getIntent();
        this.pendingPoints = String.valueOf(intent4 != null ? intent4.getStringExtra("pending_points") : null);
    }

    private final void gmzPK() {
        RecyclerView recyclerView = (RecyclerView) findViewById(Mp.W7Cnq5.rvPassbookPendingEntries);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        net.one97.paytm.coins.adapter.MY3jR mY3jR = new net.one97.paytm.coins.adapter.MY3jR(this);
        this.adapter = mY3jR;
        recyclerView.setAdapter(mY3jR);
        RecyclerView.VI3TfJlk layoutManager = recyclerView.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        recyclerView.addOnScrollListener(new MY3jR((LinearLayoutManager) layoutManager, this));
        PaytmCoinsViewModel paytmCoinsViewModel = this.viewModel;
        net.one97.paytm.coins.adapter.MY3jR mY3jR2 = null;
        if (paytmCoinsViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paytmCoinsViewModel = null;
        }
        ArrayList loyaltyPendingList = paytmCoinsViewModel.getLoyaltyPendingList();
        if (loyaltyPendingList != null) {
            net.one97.paytm.coins.adapter.MY3jR mY3jR3 = this.adapter;
            if (mY3jR3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                mY3jR2 = mY3jR3;
            }
            if (mY3jR2 != null) {
                mY3jR2.updateData(loyaltyPendingList);
            }
        }
    }

    public static final Unit i2VlO(PaytmCoinPendingListActivity paytmCoinPendingListActivity, Boolean bool) {
        net.one97.paytm.coins.adapter.MY3jR mY3jR = paytmCoinPendingListActivity.adapter;
        net.one97.paytm.coins.adapter.MY3jR mY3jR2 = null;
        if (mY3jR == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            mY3jR = null;
        }
        mY3jR.rjljd6i(false);
        net.one97.paytm.coins.adapter.MY3jR mY3jR3 = paytmCoinPendingListActivity.adapter;
        if (mY3jR3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            mY3jR2 = mY3jR3;
        }
        mY3jR2.notifyDataSetChanged();
        return Unit.INSTANCE;
    }

    private final void initViews() {
        TextView textView = (TextView) findViewById(Mp.W7Cnq5.tv_points_to_credit);
        int i10 = Mp.HicDZW.points_to_pending;
        String str = this.pendingPoints;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pendingPoints");
            str = null;
        }
        textView.setText(getString(i10, str));
        ImageView imageView = (ImageView) findViewById(Mp.W7Cnq5.ic_back_arrow);
        imageView.setColorFilter(fc6oya3h.RFQ3AA8.eLbhX59K(this, Mp.LNd998w.color_EFB866));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.coins.activity.SFMiYa
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PaytmCoinPendingListActivity.xINpNt2d(this.njNibPNp, view);
            }
        });
        net.one97.paytm.vipcashback.utils.RNKsLmd rNKsLmd = net.one97.paytm.vipcashback.utils.RNKsLmd.eszJ2B0a;
        Intrinsics.checkNotNull(imageView);
        net.one97.paytm.vipcashback.utils.RNKsLmd.eLbhX59K(rNKsLmd, imageView, 0, 2, null);
        ((AppBarLayout) findViewById(Mp.W7Cnq5.appbar_pending)).zDWsfFRp(this);
    }

    public static final void xINpNt2d(PaytmCoinPendingListActivity paytmCoinPendingListActivity, View view) {
        paytmCoinPendingListActivity.finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        super.attachBaseContext(net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().getBaseContext(newBase));
        ssvz6b3.MY3jR.aXYSYCVY(this);
    }

    @Override // net.one97.paytm.coins.adapter.MY3jR.InterfaceC1604MY3jR
    public void n84TFkA9(int position, p653vc.N1vNRFSd transaction) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        p592tc.JQAVH jqavh = new p592tc.JQAVH();
        Bundle bundle = new Bundle();
        bundle.putSerializable("loyalty_model_key", transaction);
        jqavh.setArguments(bundle);
        jqavh.show(getSupportFragmentManager(), "Transaction Details Bottomsheet");
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(Mp.GU39Hcg.activity_paytm_coin_pending_list);
        PaytmCoinsViewModel paytmCoinsViewModel = (PaytmCoinsViewModel) net.one97.paytm.referral.utility.RFQ3AA8.eLbhX59K(this, PaytmCoinsViewModel.class);
        this.viewModel = paytmCoinsViewModel;
        PaytmCoinsViewModel paytmCoinsViewModel2 = null;
        if (paytmCoinsViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paytmCoinsViewModel = null;
        }
        paytmCoinsViewModel.getCreditPointsSuccess().observe(this, new RNKsLmd() { // from class: net.one97.paytm.coins.activity.Bv3FS
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                PaytmCoinPendingListActivity.fdmP9GD(this.njNibPNp, obj);
            }
        });
        PaytmCoinsViewModel paytmCoinsViewModel3 = this.viewModel;
        if (paytmCoinsViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            paytmCoinsViewModel2 = paytmCoinsViewModel3;
        }
        paytmCoinsViewModel2.getListEmptyObserver().observe(this, new AAnYcst(new Function1() { // from class: net.one97.paytm.coins.activity.VVpVRy
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PaytmCoinPendingListActivity.i2VlO(this.njNibPNp, (Boolean) obj);
            }
        }));
        getData();
        initViews();
        gmzPK();
    }

    @Override // com.google.android.material.appbar.AppBarLayout.AAnYcst
    public void onOffsetChanged(AppBarLayout appBarLayout, int verticalOffset) {
        TextView textView = (TextView) findViewById(Mp.W7Cnq5.tv_points_to_credit_header);
        if (verticalOffset == 0 || verticalOffset >= -180) {
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        int i10 = Mp.HicDZW.points_to_pending;
        String str = this.pendingPoints;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pendingPoints");
            str = null;
        }
        textView.setText(getString(i10, str));
    }

    public final String vo5p9AUA() {
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("excludedId") : null;
        return (stringExtra == null || stringExtra.length() == 0) ? "" : stringExtra;
    }
}
