package net.one97.paytm;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class TeLT1 extends androidx.recyclerview.widget.Gyx10a {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends MY3jR {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
        }

        public static final void sMxPLer(IWl30kg.MY3jR mY3jR, View view) {
            mY3jR.aXYSYCVY().invoke();
        }

        @Override // net.one97.paytm.TeLT1.MY3jR
        public void n84TFkA9(IWl30kg phoenixDebugSetting) {
            Intrinsics.checkNotNullParameter(phoenixDebugSetting, "phoenixDebugSetting");
            final IWl30kg.MY3jR mY3jR = (IWl30kg.MY3jR) phoenixDebugSetting;
            Button button = (Button) this.itemView.findViewById(R.id.button);
            button.setText(mY3jR.eLbhX59K());
            button.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.LuF0Mbnr
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TeLT1.AAnYcst.sMxPLer(mY3jR, view);
                }
            });
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends MY3jR {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
        }

        public static final void sMxPLer(IWl30kg.RFQ3AA8 rfq3aa8, Switch r10, View view, View view2) {
            net.one97.paytm.phoenix.util.PGzD6265.eszJ2B0a.aXYSYCVY(rfq3aa8.eLbhX59K(), r10.isChecked());
            Toast.makeText(view.getContext(), rfq3aa8.zDWsfFRp() + " : " + r10.isChecked(), 0).show();
        }

        @Override // net.one97.paytm.TeLT1.MY3jR
        public void n84TFkA9(IWl30kg phoenixDebugSetting) {
            Intrinsics.checkNotNullParameter(phoenixDebugSetting, "phoenixDebugSetting");
            final IWl30kg.RFQ3AA8 rfq3aa8 = (IWl30kg.RFQ3AA8) phoenixDebugSetting;
            final View view = this.itemView;
            TextView textView = (TextView) view.findViewById(R.id.tv_setting_name);
            TextView textView2 = (TextView) view.findViewById(R.id.tv_description);
            final Switch r10 = (Switch) view.findViewById(R.id.switch_setting);
            textView.setText(rfq3aa8.zDWsfFRp());
            if (rfq3aa8.aXYSYCVY().length() > 0) {
                textView2.setVisibility(0);
            }
            textView2.setText(rfq3aa8.aXYSYCVY());
            r10.setChecked(net.one97.paytm.phoenix.util.PGzD6265.eszJ2B0a.eszJ2B0a(rfq3aa8.eLbhX59K()));
            r10.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.Rdh1Vb
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    TeLT1.LNd998w.sMxPLer(rfq3aa8, r10, view, view2);
                }
            });
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR extends RecyclerView.GMtmhHQ {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
        }

        public abstract void n84TFkA9(IWl30kg iWl30kg);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends MY3jR {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
        }

        public static final void sMxPLer(EditText editText, IWl30kg.AAnYcst aAnYcst, View view) {
            aAnYcst.aXYSYCVY().invoke(editText.getText().toString());
        }

        @Override // net.one97.paytm.TeLT1.MY3jR
        public void n84TFkA9(IWl30kg phoenixDebugSetting) {
            Intrinsics.checkNotNullParameter(phoenixDebugSetting, "phoenixDebugSetting");
            final IWl30kg.AAnYcst aAnYcst = (IWl30kg.AAnYcst) phoenixDebugSetting;
            View view = this.itemView;
            final EditText editText = (EditText) view.findViewById(R.id.editText);
            Button button = (Button) view.findViewById(R.id.button);
            editText.setHint(aAnYcst.zDWsfFRp());
            button.setText(aAnYcst.eLbhX59K());
            button.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.IeqQhX
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    TeLT1.RFQ3AA8.sMxPLer(editText, aAnYcst, view2);
                }
            });
        }
    }

    public TeLT1() {
        super(JYfojWs.eszJ2B0a());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int i10) {
        IWl30kg iWl30kg = (IWl30kg) getCurrentList().get(i10);
        if (iWl30kg instanceof IWl30kg.MY3jR) {
            return 1;
        }
        if (iWl30kg instanceof IWl30kg.AAnYcst) {
            return 2;
        }
        if (iWl30kg instanceof IWl30kg.RFQ3AA8) {
            return 0;
        }
        throw new NoClassDefFoundError();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: rjljd6i, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(MY3jR holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        IWl30kg iWl30kg = (IWl30kg) getItem(i10);
        Intrinsics.checkNotNull(iWl30kg);
        holder.n84TFkA9(iWl30kg);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
    public MY3jR onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i10 == 0) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.row_phoenix_switch_setting, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new LNd998w(viewInflate);
        }
        if (i10 == 1) {
            View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.row_phoenix_button_setting, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate2, "inflate(...)");
            return new AAnYcst(viewInflate2);
        }
        if (i10 != 2) {
            throw new NoClassDefFoundError();
        }
        View viewInflate3 = LayoutInflater.from(parent.getContext()).inflate(R.layout.row_phoenix_edit_text_setting, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate3, "inflate(...)");
        return new RFQ3AA8(viewInflate3);
    }
}
