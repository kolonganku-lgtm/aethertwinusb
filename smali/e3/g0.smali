###### Class e3.g0 (e3.g0)
.class public final synthetic Le3/g0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lxyz/aethersx2/android/b$c;
.implements Landroidx/preference/Preference$d;


# instance fields
.field public final synthetic a:Lxyz/aethersx2/android/EmulationActivity$a;


# direct methods
.method public synthetic constructor <init>(Lxyz/aethersx2/android/EmulationActivity$a;I)V
    .registers 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/g0;->a:Lxyz/aethersx2/android/EmulationActivity$a;

    return-void
.end method


# virtual methods
.method public a(Landroidx/preference/Preference;Ljava/lang/Object;)Z
    .registers 3

    iget-object p1, p0, Le3/g0;->a:Lxyz/aethersx2/android/EmulationActivity$a;

    .line 1
    iget-object p1, p1, Lxyz/aethersx2/android/EmulationActivity$a;->n0:Lxyz/aethersx2/android/EmulationActivity;

    const/4 p2, 0x0

    .line 2
    iput-boolean p2, p1, Lxyz/aethersx2/android/EmulationActivity;->A:Z

    const/4 p1, 0x1

    return p1
.end method
