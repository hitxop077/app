package com.paytmbank.walletnew;

import android.content.Context;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RatingBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.compose.ui.graphics.vector.aVy.lOwuPvixBgDWa;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.paytmbank.walletnew.walletaddmoney.newdesign.view.NearByAddMoneyActivity;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Uk7yCdcm extends RecyclerView.GU39Hcg implements View.OnClickListener {
    public static final MY3jR dNE3s = new MY3jR(null);
    public final SparseBooleanArray fdmP9GD;
    public boolean gmzPK;
    public final Context njNibPNp;
    public final String pz7TsV;
    public final Fragment vo5p9AUA;
    public SimpleDateFormat vskcqLTQ;
    public final Map xINpNt2d;
    public ArrayList zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends RecyclerView.GMtmhHQ {
        public final /* synthetic */ Uk7yCdcm bBHqyf;
        public RatingBar ca3iT;
        public LinearLayout dNE3s;
        public TextView fdmP9GD;
        public TextView gmzPK;
        public LinearLayout i2VlO;
        public ImageView njNibPNp;
        public LinearLayout pz7TsV;
        public TextView vo5p9AUA;
        public TextView vskcqLTQ;
        public TextView xINpNt2d;
        public TextView zYD7SXW6;
        public RelativeLayout zigsCJW;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Uk7yCdcm uk7yCdcm, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.bBHqyf = uk7yCdcm;
            this.njNibPNp = (ImageView) itemView.findViewById(IN53Wicu.iv_nearby_icon);
            this.vo5p9AUA = (TextView) itemView.findViewById(IN53Wicu.tv_nearby_row_brand_name);
            this.ca3iT = (RatingBar) itemView.findViewById(IN53Wicu.store_rating);
            this.vskcqLTQ = (TextView) itemView.findViewById(IN53Wicu.tv_time);
            this.gmzPK = (TextView) itemView.findViewById(IN53Wicu.tv_nearby_row_brandcategory_type);
            this.zYD7SXW6 = (TextView) itemView.findViewById(IN53Wicu.tv_nearby_row_brand_address);
            this.fdmP9GD = (TextView) itemView.findViewById(IN53Wicu.tv_deal_offer);
            this.xINpNt2d = (TextView) itemView.findViewById(IN53Wicu.tv_nearby_distance);
            this.pz7TsV = (LinearLayout) itemView.findViewById(IN53Wicu.ll_nearby_call);
            this.zigsCJW = (RelativeLayout) itemView.findViewById(IN53Wicu.rl_nearby_item);
            this.i2VlO = (LinearLayout) itemView.findViewById(IN53Wicu.ll_nearby_time);
            this.dNE3s = (LinearLayout) itemView.findViewById(IN53Wicu.ll_direction_distance);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class RFQ3AA8 extends RecyclerView.GMtmhHQ {
        public final /* synthetic */ Uk7yCdcm njNibPNp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Uk7yCdcm uk7yCdcm, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.njNibPNp = uk7yCdcm;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        ArrayList arrayList = this.zYD7SXW6;
        if (arrayList == null) {
            return 0;
        }
        Intrinsics.checkNotNull(arrayList);
        return arrayList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int i10) {
        ArrayList arrayList = this.zYD7SXW6;
        if (arrayList == null) {
            return 1;
        }
        Intrinsics.checkNotNull(arrayList);
        return arrayList.get(i10) == null ? 0 : 1;
    }

    public final void mTWLV() {
        try {
            HashMap map = new HashMap();
            map.put("new_wallet_screen_type", "nearby");
            map.put(Ac.RFQ3AA8.GTM_KEY_NEW_WALLET_NEARBY_TAB_NAME, this.pz7TsV);
            MkXy0K3.dUI84(Ac.RFQ3AA8.GTM_EVENT_NEW_WALLET_NEARBY_CALL_CLICKED, map, this.njNibPNp);
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.printStackTrace();
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ viewHolder, int i10) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (viewHolder.getItemViewType() == 1) {
            ArrayList arrayList = this.zYD7SXW6;
            Intrinsics.checkNotNull(arrayList);
            XyHtCm.eszJ2B0a(arrayList.get(i10));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        Object tag;
        NearByAddMoneyActivity nearByAddMoneyActivity;
        Intrinsics.checkNotNullParameter(v10, "v");
        int id2 = v10.getId();
        if (id2 == IN53Wicu.ll_direction_distance) {
            Object tag2 = v10.getTag();
            if (tag2 == null || !(tag2 instanceof Integer)) {
                return;
            }
            rJCQt16();
            ArrayList arrayList = this.zYD7SXW6;
            Intrinsics.checkNotNull(arrayList);
            Object obj = arrayList.get(((Number) tag2).intValue());
            Intrinsics.checkNotNull(obj);
            XyHtCm.eszJ2B0a(obj);
            throw null;
        }
        if (id2 != IN53Wicu.ll_nearby_call) {
            if (id2 == IN53Wicu.tv_deal_offer && (tag = v10.getTag()) != null && (tag instanceof Integer)) {
                zPJpxWz(((Number) tag).intValue());
                return;
            }
            return;
        }
        Object tag3 = v10.getTag();
        if (uTIfLNK0()) {
            if (tag3 == null || !(tag3 instanceof Integer)) {
                return;
            }
            mTWLV();
            ArrayList arrayList2 = this.zYD7SXW6;
            Intrinsics.checkNotNull(arrayList2);
            XyHtCm.eszJ2B0a(arrayList2.get(((Number) tag3).intValue()));
            Intrinsics.checkNotNull(null);
            throw null;
        }
        Fragment fragment = this.vo5p9AUA;
        if (fragment == null || fragment.getActivity() == null) {
            return;
        }
        FragmentActivity activity = this.vo5p9AUA.getActivity();
        Intrinsics.checkNotNull(activity);
        if (activity.isFinishing() || !(this.vo5p9AUA.getActivity() instanceof NearByAddMoneyActivity) || (nearByAddMoneyActivity = (NearByAddMoneyActivity) this.vo5p9AUA.getActivity()) == null) {
            return;
        }
        nearByAddMoneyActivity.showCallServiceNotAvailableMsg();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i10 == 0) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(UpCEL.item_view_divider_addmoney, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new RFQ3AA8(this, viewInflate);
        }
        View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(UpCEL.item_nearby_row_addmoney, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate2, "inflate(...)");
        return new AAnYcst(this, viewInflate2);
    }

    public final void q1ORKN() {
        this.fdmP9GD.clear();
        ArrayList arrayList = this.zYD7SXW6;
        Intrinsics.checkNotNull(arrayList);
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.fdmP9GD.append(i10, false);
        }
    }

    public final void qLLw0g(ArrayList currenttabCurrentData) {
        Intrinsics.checkNotNullParameter(currenttabCurrentData, "currenttabCurrentData");
        this.zYD7SXW6 = new ArrayList(currenttabCurrentData);
        q1ORKN();
        notifyDataSetChanged();
    }

    public final void rJCQt16() {
        try {
            HashMap map = new HashMap();
            map.put("new_wallet_screen_type", "nearby");
            map.put(Ac.RFQ3AA8.GTM_KEY_NEW_WALLET_NEARBY_TAB_NAME, this.pz7TsV);
            MkXy0K3.dUI84(Ac.RFQ3AA8.GTM_EVENT_NEW_WALLET_NEARBY_DISTANCE_ICON_CLICKED, map, this.njNibPNp);
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.printStackTrace();
            }
        }
    }

    public final void rjljd6i() {
        ArrayList arrayList = this.zYD7SXW6;
        if (arrayList == null) {
            return;
        }
        Intrinsics.checkNotNull(arrayList);
        arrayList.clear();
        q1ORKN();
        notifyDataSetChanged();
    }

    public final boolean uTIfLNK0() {
        int i10 = Calendar.getInstance().get(11);
        return i10 >= 11 && i10 <= 20;
    }

    public final void zPJpxWz(int i10) {
        ArrayList arrayList = this.zYD7SXW6;
        Intrinsics.checkNotNull(arrayList);
        XyHtCm.eszJ2B0a(arrayList.get(i10));
    }

    public Uk7yCdcm(Fragment fragment, ArrayList arrayList, Context context, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Map mapSynchronizedMap = Collections.synchronizedMap(new WeakHashMap());
        Intrinsics.checkNotNullExpressionValue(mapSynchronizedMap, "synchronizedMap(...)");
        this.xINpNt2d = mapSynchronizedMap;
        this.fdmP9GD = new SparseBooleanArray();
        this.vskcqLTQ = new SimpleDateFormat(lOwuPvixBgDWa.YRizuxpqWH);
        this.vo5p9AUA = fragment;
        this.zYD7SXW6 = arrayList;
        this.njNibPNp = context;
        this.gmzPK = z10;
        q1ORKN();
    }
}
