package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.view.viewholder.SmartRemainderVH;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LytUrgentCommsBinding extends VI3TfJlk {
    public final LinearLayout accMainLayout;
    public final RecyclerView accUrgentCommsRv;
    protected CustomAction mCustomAction;
    protected SmartRemainderVH mHandler;
    protected View mView;

    public LytUrgentCommsBinding(Object obj, android.view.View view, int i10, LinearLayout linearLayout, RecyclerView recyclerView) {
        super(obj, view, i10);
        this.accMainLayout = linearLayout;
        this.accUrgentCommsRv = recyclerView;
    }

    public static LytUrgentCommsBinding bind(android.view.View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LytUrgentCommsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public CustomAction getCustomAction() {
        return this.mCustomAction;
    }

    public SmartRemainderVH getHandler() {
        return this.mHandler;
    }

    public View getView() {
        return this.mView;
    }

    public abstract void setCustomAction(CustomAction customAction);

    public abstract void setHandler(SmartRemainderVH smartRemainderVH);

    public abstract void setView(View view);

    @Deprecated
    public static LytUrgentCommsBinding bind(android.view.View view, Object obj) {
        return (LytUrgentCommsBinding) VI3TfJlk.bind(obj, view, R.layout.lyt_urgent_comms);
    }

    @Deprecated
    public static LytUrgentCommsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LytUrgentCommsBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_urgent_comms, viewGroup, z10, obj);
    }

    public static LytUrgentCommsBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LytUrgentCommsBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LytUrgentCommsBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_urgent_comms, null, false, obj);
    }
}
