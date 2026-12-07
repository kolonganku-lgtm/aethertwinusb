package xyz.aethersx2.android;

/* JADX INFO: loaded from: classes.dex */
public class HotkeyInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f5035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f5036b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f5037c;

    public HotkeyInfo(String str, String str2, String str3) {
        this.f5035a = str;
        this.f5036b = str2;
        this.f5037c = str3;
    }

    public String getBindingConfigKey() {
        return String.format("Hotkeys/%s", this.f5036b);
    }

    public String getCategory() {
        return this.f5035a;
    }

    public String getDisplayName() {
        return this.f5037c;
    }

    public String getName() {
        return this.f5036b;
    }
}
