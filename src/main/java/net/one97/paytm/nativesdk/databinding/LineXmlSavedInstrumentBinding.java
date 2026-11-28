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
public abstract class LineXmlSavedInstrumentBinding extends VI3TfJlk {
    public final LinearLayout separatorLine;

    public LineXmlSavedInstrumentBinding(Object obj, View view, int i10, LinearLayout linearLayout) {
        super(obj, view, i10);
        this.separatorLine = linearLayout;
    }

    public static LineXmlSavedInstrumentBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LineXmlSavedInstrumentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static LineXmlSavedInstrumentBinding bind(View view, Object obj) {
        return (LineXmlSavedInstrumentBinding) VI3TfJlk.bind(obj, view, R.layout.line_xml_saved_instrument);
    }

    @Deprecated
    public static LineXmlSavedInstrumentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LineXmlSavedInstrumentBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.line_xml_saved_instrument, viewGroup, z10, obj);
    }

    public static LineXmlSavedInstrumentBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LineXmlSavedInstrumentBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LineXmlSavedInstrumentBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.line_xml_saved_instrument, null, false, obj);
    }
}
