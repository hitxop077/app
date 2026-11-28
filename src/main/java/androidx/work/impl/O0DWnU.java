package androidx.work.impl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class O0DWnU extends lf2n1xp.AAnYcst {
    public O0DWnU() {
        super(17, 18);
    }

    @Override // lf2n1xp.AAnYcst
    public void migrate(pg42gf77.RFQ3AA8 rfq3aa8) {
        rfq3aa8.qTUhfZ("ALTER TABLE `WorkSpec` ADD COLUMN `next_schedule_time_override` INTEGER NOT NULL DEFAULT 9223372036854775807");
        rfq3aa8.qTUhfZ("ALTER TABLE `WorkSpec` ADD COLUMN `next_schedule_time_override_generation` INTEGER NOT NULL DEFAULT 0");
    }
}
