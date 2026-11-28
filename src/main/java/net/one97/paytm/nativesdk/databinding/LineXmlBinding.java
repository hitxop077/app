package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class LineXmlBinding extends VI3TfJlk {
    public final LinearLayout separatorLine;

    public LineXmlBinding(Object obj, View view, int i10, LinearLayout linearLayout) {
        super(obj, view, i10);
        this.separatorLine = linearLayout;
    }

    public static LineXmlBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LineXmlBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static LineXmlBinding bind(View view, Object obj) {
        return (LineXmlBinding) VI3TfJlk.bind(obj, view, R.layout.line_xml);
    }

    @Deprecated
    public static LineXmlBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LineXmlBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.line_xml, viewGroup, z10, obj);
    }

    public static LineXmlBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LineXmlBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LineXmlBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.line_xml, null, false, obj);
    }
}
