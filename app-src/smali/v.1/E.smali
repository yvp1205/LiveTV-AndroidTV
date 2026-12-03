.class public final Lv/E;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final synthetic a:Lv/J;


# direct methods
.method public constructor <init>(Lv/J;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lv/E;->a:Lv/J;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    .line 1
    iget-object v0, p0, Lv/E;->a:Lv/J;

    .line 2
    .line 3
    iget-boolean v1, v0, Lv/J;->V:Z

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-object v0, v0, Lv/J;->r:Lr/s;

    .line 8
    .line 9
    const/4 v1, 0x2

    .line 10
    invoke-virtual {v0, v1}, Lr/s;->e(I)Z

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method
