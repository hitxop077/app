package Y0;

import S0.AXWzg4r;
import S0.O5Z56VT6;
import S0.XR9Xco;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.zxing.VI3TfJlk;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 extends ArrayAdapter {
    public final Context njNibPNp;

    public RFQ3AA8(Context context) {
        super(context, AXWzg4r.history_list_item, new ArrayList());
        this.njNibPNp = context;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        String string;
        String string2;
        if (!(view instanceof LinearLayout)) {
            view = LayoutInflater.from(this.njNibPNp).inflate(AXWzg4r.history_list_item, viewGroup, false);
        }
        AAnYcst aAnYcst = (AAnYcst) getItem(i10);
        VI3TfJlk vI3TfJlkAXYSYCVY = aAnYcst.aXYSYCVY();
        if (vI3TfJlkAXYSYCVY != null) {
            string = vI3TfJlkAXYSYCVY.osx7Pl0E();
            string2 = aAnYcst.eszJ2B0a();
        } else {
            Resources resources = getContext().getResources();
            string = resources.getString(XR9Xco.history_empty);
            string2 = resources.getString(XR9Xco.history_empty_detail);
        }
        ((TextView) view.findViewById(O5Z56VT6.history_title)).setText(string);
        ((TextView) view.findViewById(O5Z56VT6.history_detail)).setText(string2);
        return view;
    }
}
