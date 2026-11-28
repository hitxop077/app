package Gg;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.R;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0003R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0018\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015¨\u0006\u0019"}, d2 = {"LGg/AAnYcst;", "Lsd/W7Cnq5;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "oXxpXY", "wPmIc", "Landroid/widget/LinearLayout;", "njNibPNp", "Landroid/widget/LinearLayout;", "proceedUnistallView", "vo5p9AUA", "instructionLayoutView", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AAnYcst extends p562sd.W7Cnq5 {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public LinearLayout proceedUnistallView;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public LinearLayout instructionLayoutView;

    public static final void dxmdhl6(AAnYcst aAnYcst, View view) {
        aAnYcst.oXxpXY();
        aAnYcst.startActivityForResult(new Intent("android.settings.SETTINGS"), 0);
    }

    public final void oXxpXY() {
        try {
            if (getContext() != null) {
                p601tl.LNd998w.zPJpxWz(getContext(), "Fraud_Remote_Share", "Uninstall_clicked", null, null, "Fraud_Blocker_Screen", "home");
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.uninstall_remote_app_layout, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.proceedUnistallView = (LinearLayout) view.findViewById(R.id.proceed_layout);
        this.instructionLayoutView = (LinearLayout) view.findViewById(R.id.instruction_unistall_view);
        LinearLayout linearLayout = this.proceedUnistallView;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("proceedUnistallView");
            linearLayout = null;
        }
        linearLayout.setOnClickListener(new View.OnClickListener() { // from class: Gg.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AAnYcst.dxmdhl6(this.njNibPNp, view2);
            }
        });
        wPmIc();
    }

    public final void wPmIc() {
        Context context = getContext();
        if (context != null) {
            for (int i10 = 0; i10 < 4; i10++) {
                LinearLayout linearLayout = null;
                View viewInflate = LayoutInflater.from(context).inflate(R.layout.unistall_instruction_item, (ViewGroup) null);
                TextView textView = (TextView) viewInflate.findViewById(R.id.title1);
                TextView textView2 = (TextView) viewInflate.findViewById(R.id.title2);
                View viewFindViewById = viewInflate.findViewById(R.id.line1);
                View viewFindViewById2 = viewInflate.findViewById(R.id.line2);
                ImageView imageView = (ImageView) viewInflate.findViewById(R.id.circleImv);
                if (i10 == 0) {
                    imageView.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(context, R.drawable.uninstall_circle_green));
                    viewFindViewById.setVisibility(8);
                    textView.setText(getString(R.string.instruction_text1));
                    textView2.setText(getString(R.string.instruction_text1_hindi));
                } else if (i10 == 1) {
                    textView.setText(getString(R.string.instruction_text2));
                    textView2.setText(getString(R.string.instruction_text2_hindi));
                } else if (i10 == 2) {
                    textView.setText(getString(R.string.instruction_text3));
                    textView2.setText(getString(R.string.instruction_text3_hindi));
                } else if (i10 == 3) {
                    textView.setText(getString(R.string.instruction_text4));
                    textView2.setText(getString(R.string.instruction_text4_hindi));
                    viewFindViewById2.setVisibility(8);
                }
                LinearLayout linearLayout2 = this.instructionLayoutView;
                if (linearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("instructionLayoutView");
                } else {
                    linearLayout = linearLayout2;
                }
                linearLayout.addView(viewInflate);
            }
        }
    }
}
