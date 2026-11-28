package net.one97.paytm.passbook.uthlisting.ui.viewholder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class AliKj1I extends RecyclerView.GMtmhHQ {
    public static final MY3jR gmzPK = new MY3jR(null);
    public static final int zYD7SXW6 = 8;
    public final AAnYcst njNibPNp;
    public final AppCompatTextView vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void onShowMoreClicked();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AliKj1I eszJ2B0a(LayoutInflater inflator, ViewGroup parent, AAnYcst listener) {
            Intrinsics.checkNotNullParameter(inflator, "inflator");
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(listener, "listener");
            View viewInflate = inflator.inflate(net.one97.paytm.passbook.VI3TfJlk.uth_show_more_layout, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new AliKj1I(viewInflate, listener);
        }

        public MY3jR() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AliKj1I(View itemView, AAnYcst listener) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.njNibPNp = listener;
        View viewFindViewById = itemView.findViewById(net.one97.paytm.passbook.U080F.showMoreTV);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.vo5p9AUA = (AppCompatTextView) viewFindViewById;
    }

    public static final void bsO5Vo(AliKj1I aliKj1I, View view) {
        aliKj1I.njNibPNp.onShowMoreClicked();
    }

    public final void bind() {
        p447oi.W7Cnq5 w7Cnq5 = p447oi.W7Cnq5.eszJ2B0a;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        p447oi.W7Cnq5.zDWsfFRp(w7Cnq5, itemView, 0, 2, null);
        this.vo5p9AUA.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.passbook.uthlisting.ui.viewholder.PGzD6265
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AliKj1I.bsO5Vo(this.njNibPNp, view);
            }
        });
    }
}
