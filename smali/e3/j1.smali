###### Class e3.j1 (e3.j1)
.class public Le3/j1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/SeekBar$OnSeekBarChangeListener;


# instance fields
.field public final synthetic a:Lxyz/aethersx2/android/j;


# direct methods
.method public constructor <init>(Lxyz/aethersx2/android/j;)V
    .registers 2

    .line 1
    iput-object p1, p0, Le3/j1;->a:Lxyz/aethersx2/android/j;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onProgressChanged(Landroid/widget/SeekBar;IZ)V
    .registers 4

    .line 1
    iget-object p1, p0, Le3/j1;->a:Lxyz/aethersx2/android/j;

    invoke-static {p1, p2}, Lxyz/aethersx2/android/j;->a(Lxyz/aethersx2/android/j;I)V

    return-void
.end method

.method public onStartTrackingTouch(Landroid/widget/SeekBar;)V
    .registers 2

    return-void
.end method

.method public onStopTrackingTouch(Landroid/widget/SeekBar;)V
    .registers 2

    return-void
.end method
