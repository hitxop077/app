package net.one97.paytm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import com.paytm.utility.RoboTextView;
import net.one97.paytm.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class LayoutFlightBookingDetailsBinding extends VI3TfJlk {
    public final LinearLayout lytStationDetails;
    public final LayoutTimerViewBinding lytTimerView;
    public final RoboTextView tvConvfeeDetails;
    public final RoboTextView tvPassengerDetails;
    public final RoboTextView tvViewDetails;
    public final View view;

    public LayoutFlightBookingDetailsBinding(Object obj, View view, int i10, LinearLayout linearLayout, LayoutTimerViewBinding layoutTimerViewBinding, RoboTextView roboTextView, RoboTextView roboTextView2, RoboTextView roboTextView3, View view2) {
        super(obj, view, i10);
        this.lytStationDetails = linearLayout;
        this.lytTimerView = layoutTimerViewBinding;
        this.tvConvfeeDetails = roboTextView;
        this.tvPassengerDetails = roboTextView2;
        this.tvViewDetails = roboTextView3;
        this.view = view2;
    }

    public static LayoutFlightBookingDetailsBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LayoutFlightBookingDetailsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static LayoutFlightBookingDetailsBinding bind(View view, Object obj) {
        return (LayoutFlightBookingDetailsBinding) VI3TfJlk.bind(obj, view, R.layout.layout_flight_booking_details);
    }

    @Deprecated
    public static LayoutFlightBookingDetailsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LayoutFlightBookingDetailsBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_flight_booking_details, viewGroup, z10, obj);
    }

    public static LayoutFlightBookingDetailsBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LayoutFlightBookingDetailsBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutFlightBookingDetailsBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_flight_booking_details, null, false, obj);
    }
}
