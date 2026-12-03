.class public abstract Lw1/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lw1/g;


# instance fields
.field public final j:Lw1/h;


# direct methods
.method public constructor <init>(Lw1/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw1/a;->j:Lw1/h;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;LD1/p;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-interface {p2, p1, p0}, LD1/p;->g(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public d(Lw1/h;)Lw1/g;
    .locals 1

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, LE1/h;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lw1/a;->getKey()Lw1/h;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-static {v0, p1}, LE1/h;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    return-object p1
.end method

.method public bridge e(Lw1/h;)Lw1/i;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Le1/d;->s(Lw1/g;Lw1/h;)Lw1/i;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final getKey()Lw1/h;
    .locals 1

    .line 1
    iget-object v0, p0, Lw1/a;->j:Lw1/h;

    .line 2
    .line 3
    return-object v0
.end method

.method public final bridge i(Lw1/i;)Lw1/i;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Le1/d;->u(Lw1/g;Lw1/i;)Lw1/i;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
