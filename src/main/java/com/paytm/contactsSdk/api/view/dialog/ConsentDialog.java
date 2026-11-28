package com.paytm.contactsSdk.api.view.dialog;

import android.app.Dialog;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.paytm.contactsSdk.R;
import com.paytm.contactsSdk.api.model.ConsentUIMetaInfo;
import com.paytm.contactsSdk.api.util.LinkExtensionKt;
import com.paytm.contactsSdk.api.view.dialog.ConsentDialog;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/paytm/contactsSdk/api/view/dialog/ConsentDialog;", "Landroid/app/Dialog;", "activity", "Landroidx/appcompat/app/AppCompatActivity;", "allowClick", "Landroid/view/View$OnClickListener;", "skipClick", "consentMetaMetaInfo", "Lcom/paytm/contactsSdk/api/model/ConsentUIMetaInfo;", "(Landroidx/appcompat/app/AppCompatActivity;Landroid/view/View$OnClickListener;Landroid/view/View$OnClickListener;Lcom/paytm/contactsSdk/api/model/ConsentUIMetaInfo;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ConsentDialog extends Dialog {
    private final AppCompatActivity activity;
    private final View.OnClickListener allowClick;
    private final ConsentUIMetaInfo consentMetaMetaInfo;
    private final View.OnClickListener skipClick;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConsentDialog(AppCompatActivity activity, View.OnClickListener allowClick, View.OnClickListener skipClick, ConsentUIMetaInfo consentMetaMetaInfo) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(allowClick, "allowClick");
        Intrinsics.checkNotNullParameter(skipClick, "skipClick");
        Intrinsics.checkNotNullParameter(consentMetaMetaInfo, "consentMetaMetaInfo");
        this.activity = activity;
        this.allowClick = allowClick;
        this.skipClick = skipClick;
        this.consentMetaMetaInfo = consentMetaMetaInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$2(ConsentDialog consentDialog, View view) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(consentDialog.consentMetaMetaInfo.getTnCLink()));
        consentDialog.getContext().startActivity(intent);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Window window = getWindow();
        Intrinsics.checkNotNull(window);
        window.setBackgroundDrawable(new ColorDrawable(0));
        requestWindowFeature(1);
        setContentView(R.layout.dialog_consent);
        Button button = (Button) findViewById(R.id.allow_btn);
        button.setText(this.activity.getString(this.consentMetaMetaInfo.getConfirmationButtonText()));
        button.setOnClickListener(this.allowClick);
        TextView textView = (TextView) findViewById(R.id.skip_tv);
        textView.setText(this.activity.getString(this.consentMetaMetaInfo.getDeniedButtonText()));
        textView.setOnClickListener(this.skipClick);
        int i10 = R.id.consent_description;
        ((TextView) findViewById(i10)).setText(this.activity.getString(this.consentMetaMetaInfo.getDescriptionText()));
        ((TextView) findViewById(R.id.header_tv)).setText(this.activity.getString(this.consentMetaMetaInfo.getHeaderText()));
        View viewFindViewById = findViewById(i10);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        LinkExtensionKt.makeLinks((TextView) viewFindViewById, new Pair(this.activity.getString(this.consentMetaMetaInfo.getTnCText()), new View.OnClickListener() { // from class: R4.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ConsentDialog.onCreate$lambda$2(this.njNibPNp, view);
            }
        }));
    }
}
