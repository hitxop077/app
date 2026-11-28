package net.one97.paytm.nativesdk.savedCardProfile;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\rB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lnet/one97/paytm/nativesdk/savedCardProfile/AddSavedCardBottomSheet;", "Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "Landroid/view/View$OnClickListener;", "context", "Landroid/content/Context;", "listener", "Lnet/one97/paytm/nativesdk/savedCardProfile/AddSavedCardBottomSheet$AddCardListener;", "<init>", "(Landroid/content/Context;Lnet/one97/paytm/nativesdk/savedCardProfile/AddSavedCardBottomSheet$AddCardListener;)V", "onClick", "", "v", "Landroid/view/View;", "AddCardListener", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AddSavedCardBottomSheet extends BottomSheetDialog implements View.OnClickListener {
    public static final int $stable = 8;
    private final AddCardListener listener;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/savedCardProfile/AddSavedCardBottomSheet$AddCardListener;", "", "onAddCardProceed", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface AddCardListener {
        void onAddCardProceed();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddSavedCardBottomSheet(Context context, AddCardListener listener) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
        View viewInflate = View.inflate(getContext(), R.layout.dialog_add_saved_card, null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.tvAddCardProceed);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.tvAddCardCancel);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.imgCancel);
        setContentView(viewInflate);
        textView2.setOnClickListener(this);
        textView.setOnClickListener(this);
        imageView.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        if (v10 != null) {
            int id2 = v10.getId();
            if (id2 == R.id.tvAddCardCancel) {
                dismiss();
                return;
            }
            if (id2 == R.id.tvAddCardProceed) {
                this.listener.onAddCardProceed();
                dismiss();
            } else if (id2 == R.id.imgCancel) {
                dismiss();
            }
        }
    }
}
