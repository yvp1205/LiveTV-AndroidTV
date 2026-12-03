.class public final Ll1/i;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ll1/f;

.field public final b:Ljava/lang/String;

.field public final c:Ll1/p;


# direct methods
.method public constructor <init>(Ll1/f;Ljava/lang/String;)V
    .locals 1

    .line 1
    sget-object v0, Ll1/s;->a:Ll1/s;

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Ll1/i;->a:Ll1/f;

    .line 4
    iput-object p2, p0, Ll1/i;->b:Ljava/lang/String;

    .line 5
    iput-object v0, p0, Ll1/i;->c:Ll1/p;

    return-void
.end method

.method public constructor <init>(Ll1/f;Ljava/lang/String;Ll1/p;)V
    .locals 0

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    iput-object p1, p0, Ll1/i;->a:Ll1/f;

    .line 8
    iput-object p2, p0, Ll1/i;->b:Ljava/lang/String;

    .line 9
    iput-object p3, p0, Ll1/i;->c:Ll1/p;

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;Ljava/lang/Object;Lk1/k;)V
    .locals 1

    .line 1
    new-instance v0, Ll1/n;

    .line 2
    .line 3
    invoke-direct {v0, p2, p1}, Ll1/n;-><init>(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Ll1/i;->c:Ll1/p;

    .line 7
    .line 8
    invoke-interface {p1, v0}, Ll1/p;->d(Ll1/n;)Ljava/nio/ByteBuffer;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-nez p3, :cond_0

    .line 13
    .line 14
    const/4 p2, 0x0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance p2, Ll1/a;

    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    invoke-direct {p2, v0, p0, p3}, Ll1/a;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    :goto_0
    iget-object p3, p0, Ll1/i;->a:Ll1/f;

    .line 23
    .line 24
    iget-object v0, p0, Ll1/i;->b:Ljava/lang/String;

    .line 25
    .line 26
    invoke-interface {p3, v0, p1, p2}, Ll1/f;->g(Ljava/lang/String;Ljava/nio/ByteBuffer;Ll1/e;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public b(Ll1/o;)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    new-instance v0, Ll1/n;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object p0, v0, Ll1/n;->k:Ljava/lang/Object;

    .line 11
    .line 12
    iput-object p1, v0, Ll1/n;->j:Ljava/lang/Object;

    .line 13
    .line 14
    move-object p1, v0

    .line 15
    :goto_0
    iget-object v0, p0, Ll1/i;->a:Ll1/f;

    .line 16
    .line 17
    iget-object v1, p0, Ll1/i;->b:Ljava/lang/String;

    .line 18
    .line 19
    invoke-interface {v0, v1, p1}, Ll1/f;->e(Ljava/lang/String;Ll1/d;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method
