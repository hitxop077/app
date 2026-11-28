package cozkde5;

import android.widget.CompoundButton;
import androidx.databinding.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class MY3jR {

    /* JADX INFO: renamed from: cozkde5.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C1304MY3jR implements CompoundButton.OnCheckedChangeListener {
        public final /* synthetic */ CompoundButton.OnCheckedChangeListener njNibPNp;
        public final /* synthetic */ GU39Hcg vo5p9AUA;

        public C1304MY3jR(CompoundButton.OnCheckedChangeListener onCheckedChangeListener, GU39Hcg gU39Hcg) {
            this.njNibPNp = onCheckedChangeListener;
            this.vo5p9AUA = gU39Hcg;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
            CompoundButton.OnCheckedChangeListener onCheckedChangeListener = this.njNibPNp;
            if (onCheckedChangeListener != null) {
                onCheckedChangeListener.onCheckedChanged(compoundButton, z10);
            }
            this.vo5p9AUA.onChange();
        }
    }

    public static void aXYSYCVY(CompoundButton compoundButton, CompoundButton.OnCheckedChangeListener onCheckedChangeListener, GU39Hcg gU39Hcg) {
        if (gU39Hcg == null) {
            compoundButton.setOnCheckedChangeListener(onCheckedChangeListener);
        } else {
            compoundButton.setOnCheckedChangeListener(new C1304MY3jR(onCheckedChangeListener, gU39Hcg));
        }
    }

    public static void eszJ2B0a(CompoundButton compoundButton, boolean z10) {
        if (compoundButton.isChecked() != z10) {
            compoundButton.setChecked(z10);
        }
    }
}
