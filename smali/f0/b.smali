###### Class f0.b (f0.b)
.class public Lf0/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic d:Lf0/m;

.field public final synthetic e:I


# direct methods
.method public constructor <init>(Lf0/c;Lf0/m;I)V
    .registers 4

    .line 1
    iput-object p2, p0, Lf0/b;->d:Lf0/m;

    iput p3, p0, Lf0/b;->e:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 3

    .line 1
    iget-object v0, p0, Lf0/b;->d:Lf0/m;

    iget v1, p0, Lf0/b;->e:I

    check-cast v0, Lb0/d$a;

    .line 2
    iget-object v0, v0, Lb0/d$a;->a:La0/b$a;

    if-eqz v0, :cond_d

    .line 3
    invoke-virtual {v0, v1}, La0/b$a;->d(I)V

    :cond_d
    return-void
.end method
