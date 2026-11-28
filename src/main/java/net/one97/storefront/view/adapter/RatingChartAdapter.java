package net.one97.storefront.view.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Map;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.view.viewmodel.RatingVHViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class RatingChartAdapter extends RecyclerView.GU39Hcg {
    private Map<Integer, Integer> chartMap;
    private int size;
    private int totalRatings;
    private RatingVHViewModel viewModel;

    /* JADX INFO: compiled from: Obfuscated */
    public class ChartViewHolder extends RecyclerView.GMtmhHQ {
        private androidx.databinding.VI3TfJlk viewBinding;

        public ChartViewHolder(androidx.databinding.VI3TfJlk vI3TfJlk) {
            super(vI3TfJlk.getRoot());
            this.viewBinding = vI3TfJlk;
        }

        private Integer getProgressNumerator(Map<Integer, Integer> map, Integer num) {
            return Integer.valueOf((map == null || num == null || !map.containsKey(num)) ? 0 : map.get(num).intValue());
        }

        public void bind(int i10) {
            int i11 = RatingChartAdapter.this.size - i10;
            this.viewBinding.setVariable(BR.ratingData, Integer.valueOf((getProgressNumerator(RatingChartAdapter.this.chartMap, Integer.valueOf(i11)).intValue() * 100) / RatingChartAdapter.this.totalRatings));
            this.viewBinding.setVariable(BR.viewModel, RatingChartAdapter.this.viewModel);
            this.viewBinding.setVariable(BR.ratingTotal, String.valueOf(getProgressNumerator(RatingChartAdapter.this.chartMap, Integer.valueOf(i11))));
            this.viewBinding.setVariable(BR.starNumber, String.valueOf(i11));
            this.viewBinding.executePendingBindings();
        }
    }

    public RatingChartAdapter(Map<Integer, Integer> map, int i10, RatingVHViewModel ratingVHViewModel) {
        this.chartMap = map;
        this.size = map != null ? map.size() : 0;
        this.totalRatings = i10;
        this.viewModel = ratingVHViewModel;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.size;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(ChartViewHolder chartViewHolder, int i10) {
        chartViewHolder.bind(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public ChartViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new ChartViewHolder(androidx.databinding.W7Cnq5.oZ7qYn(LayoutInflater.from(viewGroup.getContext()), R.layout.sf_item_chart, viewGroup, false));
    }
}
