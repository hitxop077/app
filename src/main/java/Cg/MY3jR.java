package Cg;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import net.one97.paytm.R;
import p497q7.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class MY3jR {
    public LinearLayout aXYSYCVY;
    public RadioButton dUI84;
    public RadioButton eLbhX59K;
    public Context eszJ2B0a;
    public RadioButton ivfTYNl;
    public RadioButton oZ7qYn;
    public RadioButton osx7Pl0E;
    public RadioButton q1ORKN;
    public RadioButton qLLw0g;
    public RadioButton rjljd6i;
    public RadioButton uTIfLNK0;
    public InterfaceC0020MY3jR uYRSwDm;
    public RadioGroup yxejkub;
    public RadioButton zDWsfFRp;
    public RadioButton zPJpxWz;

    /* JADX INFO: renamed from: Cg.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public interface InterfaceC0020MY3jR {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MY3jR(Context context, View view) {
        this.eszJ2B0a = context;
        if (context != 0) {
            this.uYRSwDm = (InterfaceC0020MY3jR) context;
        }
        int iMyMyVU = LNd998w.myMyVU(context);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.nps_capture_lyt);
        this.aXYSYCVY = linearLayout;
        linearLayout.setPadding(iMyMyVU, iMyMyVU, iMyMyVU, iMyMyVU * 2);
        eszJ2B0a(view);
    }

    public final void eszJ2B0a(View view) {
        RadioGroup radioGroup = (RadioGroup) view.findViewById(R.id.nps_radiogroup);
        this.yxejkub = radioGroup;
        this.eLbhX59K = (RadioButton) radioGroup.findViewById(R.id.rating_value_0);
        this.zDWsfFRp = (RadioButton) this.yxejkub.findViewById(R.id.rating_value_1);
        this.ivfTYNl = (RadioButton) this.yxejkub.findViewById(R.id.rating_value_2);
        this.osx7Pl0E = (RadioButton) this.yxejkub.findViewById(R.id.rating_value_3);
        this.dUI84 = (RadioButton) this.yxejkub.findViewById(R.id.rating_value_4);
        this.oZ7qYn = (RadioButton) this.yxejkub.findViewById(R.id.rating_value_5);
        this.rjljd6i = (RadioButton) this.yxejkub.findViewById(R.id.rating_value_6);
        this.zPJpxWz = (RadioButton) this.yxejkub.findViewById(R.id.rating_value_7);
        this.qLLw0g = (RadioButton) this.yxejkub.findViewById(R.id.rating_value_8);
        this.q1ORKN = (RadioButton) this.yxejkub.findViewById(R.id.rating_value_9);
        this.uTIfLNK0 = (RadioButton) this.yxejkub.findViewById(R.id.rating_value_10);
    }
}
