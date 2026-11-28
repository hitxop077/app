package net.one97.paytm.moneytransfer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import net.one97.paytm.pluginupi.common.model.transaction.QChIE25g;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class ItemViewCollectRequestWidgetBinding extends androidx.databinding.VI3TfJlk {
    public final TextView header;
    public final TabLayout indicatorTl;
    protected ArrayList<QChIE25g> mPendingRequests;
    public final ViewPager2 pendingRequestsVp;

    public ItemViewCollectRequestWidgetBinding(Object obj, View view, int i10, TextView textView, TabLayout tabLayout, ViewPager2 viewPager2) {
        super(obj, view, i10);
        this.header = textView;
        this.indicatorTl = tabLayout;
        this.pendingRequestsVp = viewPager2;
    }

    public static ItemViewCollectRequestWidgetBinding bind(View view) {
        androidx.databinding.W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemViewCollectRequestWidgetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public ArrayList<QChIE25g> getPendingRequests() {
        return this.mPendingRequests;
    }

    public abstract void setPendingRequests(ArrayList<QChIE25g> arrayList);

    @Deprecated
    public static ItemViewCollectRequestWidgetBinding bind(View view, Object obj) {
        return (ItemViewCollectRequestWidgetBinding) androidx.databinding.VI3TfJlk.bind(obj, view, net.one97.paytm.moneytransfer.AXWzg4r.item_view_collect_request_widget);
    }

    @Deprecated
    public static ItemViewCollectRequestWidgetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemViewCollectRequestWidgetBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.moneytransfer.AXWzg4r.item_view_collect_request_widget, viewGroup, z10, obj);
    }

    public static ItemViewCollectRequestWidgetBinding inflate(LayoutInflater layoutInflater) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemViewCollectRequestWidgetBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemViewCollectRequestWidgetBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.moneytransfer.AXWzg4r.item_view_collect_request_widget, null, false, obj);
    }
}
