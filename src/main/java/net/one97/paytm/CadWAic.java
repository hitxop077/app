package net.one97.paytm;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import com.paytm.utility.RoboTextView;
import java.util.ArrayList;
import net.one97.paytm.oauth.OauthModule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class CadWAic extends Dialog {
    public String bBHqyf;
    public Boolean ca3iT;
    public Context dNE3s;
    public RoboTextView fdmP9GD;
    public RoboTextView gmzPK;
    public View.OnClickListener i2VlO;
    public Button njNibPNp;
    public String pz7TsV;
    public RoboTextView vo5p9AUA;
    public ImageView vskcqLTQ;
    public RoboTextView xINpNt2d;
    public RoboTextView zYD7SXW6;
    public Boolean zigsCJW;

    public CadWAic(Context context, String str, View.OnClickListener onClickListener) {
        super(context);
        Boolean bool = Boolean.FALSE;
        this.zigsCJW = bool;
        this.ca3iT = bool;
        this.dNE3s = context;
        this.pz7TsV = str;
        this.i2VlO = onClickListener;
    }

    public final void aXYSYCVY() {
        this.njNibPNp = (Button) findViewById(R.id.btn_confirm_delink);
        this.vo5p9AUA = (RoboTextView) findViewById(R.id.delink_merchant_dia_title);
        this.gmzPK = (RoboTextView) findViewById(R.id.delink_merchant_dia_text);
        this.zYD7SXW6 = (RoboTextView) findViewById(R.id.btn_cancel_delink);
        this.vskcqLTQ = (ImageView) findViewById(R.id.delink_subscript_logo);
        this.xINpNt2d = (RoboTextView) findViewById(R.id.delink_linked_merchant_logo);
        this.fdmP9GD = (RoboTextView) findViewById(R.id.delink_linked_merchant_logo);
        this.vo5p9AUA.setText(this.dNE3s.getResources().getString(R.string.delink_linked_mercchant_dialog_title, this.pz7TsV));
        if (this.ca3iT.booleanValue()) {
            this.gmzPK.setText(this.dNE3s.getResources().getString(R.string.subscription_cancel_text, this.pz7TsV));
            this.njNibPNp.setText(this.dNE3s.getResources().getString(R.string.subscription_confirm_text));
            if (this.zigsCJW.booleanValue()) {
                this.vskcqLTQ.setVisibility(0);
                this.xINpNt2d.setVisibility(8);
                com.paytm.utility.imagelib.VVpVRy.zPJpxWz(getContext()).pIeOLUO0(this.bBHqyf).oZ7qYn().oFBLnx7(this.vskcqLTQ);
            } else {
                this.vskcqLTQ.setVisibility(8);
                this.xINpNt2d.setVisibility(0);
                this.xINpNt2d.setText(String.valueOf(this.pz7TsV.charAt(0)));
            }
        } else {
            this.gmzPK.setText(this.dNE3s.getResources().getString(R.string.delink_linked_merchant_dialog_txt, this.pz7TsV));
            this.fdmP9GD.setText(String.valueOf(this.pz7TsV.charAt(0)));
        }
        this.njNibPNp.setOnClickListener(this.i2VlO);
        this.zYD7SXW6.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.F2eIDhA8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.eLbhX59K(view);
            }
        });
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        zDWsfFRp("delink_popup_discarded", new ArrayList());
    }

    public final /* synthetic */ void eLbhX59K(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.pz7TsV);
        zDWsfFRp("no_clicked", arrayList);
        dismiss();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.delink_merchant_dialog);
        aXYSYCVY();
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.pz7TsV);
        zDWsfFRp("delink_popup_loaded", arrayList);
    }

    public final void zDWsfFRp(String str, ArrayList arrayList) {
        OauthModule.uTIfLNK0().sendGAMultipleLabelEvent(getContext(), "apps_linked_with_paytm", str, arrayList, null, "/apps_linked_with_paytm", "oauth", null);
    }
}
