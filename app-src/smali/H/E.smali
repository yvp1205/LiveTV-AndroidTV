.class public final LH/E;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LT/p;
.implements LT/q;
.implements Ly/h;


# instance fields
.field public final j:J

.field public final k:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(JLjava/lang/Object;)V
    .locals 0

    .line 1
    iput-wide p1, p0, LH/E;->j:J

    iput-object p3, p0, LH/E;->k:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(LT/p;J)V
    .locals 2

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, LH/E;->k:Ljava/lang/Object;

    .line 5
    invoke-interface {p1}, LT/p;->getPosition()J

    move-result-wide v0

    cmp-long p1, v0, p2

    if-ltz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    invoke-static {p1}, Lr/k;->c(Z)V

    .line 6
    iput-wide p2, p0, LH/E;->j:J

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;J)V
    .locals 0

    .line 2
    iput-object p1, p0, LH/E;->k:Ljava/lang/Object;

    iput-wide p2, p0, LH/E;->j:J

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public B([BII)V
    .locals 1

    .line 1
    iget-object v0, p0, LH/E;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LT/p;

    .line 4
    .line 5
    invoke-interface {v0, p1, p2, p3}, LT/p;->B([BII)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public C(I)V
    .locals 1

    .line 1
    iget-object v0, p0, LH/E;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LT/p;

    .line 4
    .line 5
    invoke-interface {v0, p1}, LT/p;->C(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public E(II)LT/I;
    .locals 1

    .line 1
    iget-object v0, p0, LH/E;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LT/q;

    .line 4
    .line 5
    invoke-interface {v0, p1, p2}, LT/q;->E(II)LT/I;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public a(JJ)J
    .locals 2

    .line 1
    iget-object p3, p0, LH/E;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p3, LT/k;

    .line 4
    .line 5
    iget-wide v0, p0, LH/E;->j:J

    .line 6
    .line 7
    add-long/2addr p1, v0

    .line 8
    iget-object p3, p3, LT/k;->e:[J

    .line 9
    .line 10
    const/4 p4, 0x1

    .line 11
    invoke-static {p3, p1, p2, p4}, Lr/w;->e([JJZ)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    int-to-long p1, p1

    .line 16
    return-wide p1
.end method

.method public b(J)J
    .locals 2

    .line 1
    iget-object v0, p0, LH/E;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LT/k;

    .line 4
    .line 5
    iget-object v0, v0, LT/k;->e:[J

    .line 6
    .line 7
    long-to-int p1, p1

    .line 8
    aget-wide p1, v0, p1

    .line 9
    .line 10
    iget-wide v0, p0, LH/E;->j:J

    .line 11
    .line 12
    sub-long/2addr p1, v0

    .line 13
    return-wide p1
.end method

.method public e(I)I
    .locals 1

    .line 1
    iget-object v0, p0, LH/E;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LT/p;

    .line 4
    .line 5
    invoke-interface {v0, p1}, LT/p;->e(I)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public f(JJ)J
    .locals 0

    .line 1
    iget-object p3, p0, LH/E;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p3, LT/k;

    .line 4
    .line 5
    iget-object p3, p3, LT/k;->d:[J

    .line 6
    .line 7
    long-to-int p1, p1

    .line 8
    aget-wide p1, p3, p1

    .line 9
    .line 10
    return-wide p1
.end method

.method public g([BIIZ)Z
    .locals 1

    .line 1
    iget-object p2, p0, LH/E;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p2, LT/p;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-interface {p2, p1, v0, p3, p4}, LT/p;->g([BIIZ)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public getLength()J
    .locals 4

    .line 1
    iget-object v0, p0, LH/E;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LT/p;

    .line 4
    .line 5
    invoke-interface {v0}, LT/p;->getLength()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    iget-wide v2, p0, LH/E;->j:J

    .line 10
    .line 11
    sub-long/2addr v0, v2

    .line 12
    return-wide v0
.end method

.method public getPosition()J
    .locals 4

    .line 1
    iget-object v0, p0, LH/E;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LT/p;

    .line 4
    .line 5
    invoke-interface {v0}, LT/p;->getPosition()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    iget-wide v2, p0, LH/E;->j:J

    .line 10
    .line 11
    sub-long/2addr v0, v2

    .line 12
    return-wide v0
.end method

.method public i(JJ)J
    .locals 0

    .line 1
    const-wide/16 p1, 0x0

    .line 2
    .line 3
    return-wide p1
.end method

.method public j([BII)I
    .locals 1

    .line 1
    iget-object v0, p0, LH/E;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LT/p;

    .line 4
    .line 5
    invoke-interface {v0, p1, p2, p3}, LT/p;->j([BII)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public k()V
    .locals 1

    .line 1
    iget-object v0, p0, LH/E;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LT/q;

    .line 4
    .line 5
    invoke-interface {v0}, LT/q;->k()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public m(JJ)J
    .locals 0

    .line 1
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    return-wide p1
.end method

.method public n(J)Lz/j;
    .locals 6

    .line 1
    new-instance v0, Lz/j;

    .line 2
    .line 3
    iget-object v1, p0, LH/E;->k:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v1, LT/k;

    .line 6
    .line 7
    iget-object v2, v1, LT/k;->c:[J

    .line 8
    .line 9
    long-to-int p1, p1

    .line 10
    aget-wide v3, v2, p1

    .line 11
    .line 12
    iget-object p2, v1, LT/k;->b:[I

    .line 13
    .line 14
    aget p1, p2, p1

    .line 15
    .line 16
    int-to-long p1, p1

    .line 17
    const/4 v5, 0x0

    .line 18
    move-wide v1, v3

    .line 19
    move-wide v3, p1

    .line 20
    invoke-direct/range {v0 .. v5}, Lz/j;-><init>(JJLjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    return-object v0
.end method

.method public o()V
    .locals 1

    .line 1
    iget-object v0, p0, LH/E;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LT/p;

    .line 4
    .line 5
    invoke-interface {v0}, LT/p;->o()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public q(I)V
    .locals 1

    .line 1
    iget-object v0, p0, LH/E;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LT/p;

    .line 4
    .line 5
    invoke-interface {v0, p1}, LT/p;->q(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public r()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public read([BII)I
    .locals 1

    .line 1
    iget-object v0, p0, LH/E;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LT/p;

    .line 4
    .line 5
    invoke-interface {v0, p1, p2, p3}, Lo/g;->read([BII)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public readFully([BII)V
    .locals 1

    .line 1
    iget-object v0, p0, LH/E;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LT/p;

    .line 4
    .line 5
    invoke-interface {v0, p1, p2, p3}, LT/p;->readFully([BII)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public s(LT/C;)V
    .locals 2

    .line 1
    iget-object v0, p0, LH/E;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LT/q;

    .line 4
    .line 5
    new-instance v1, Lb0/c;

    .line 6
    .line 7
    invoke-direct {v1, p0, p1, p1}, Lb0/c;-><init>(LH/E;LT/C;LT/C;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0, v1}, LT/q;->s(LT/C;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public u()J
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    return-wide v0
.end method

.method public w(J)J
    .locals 0

    .line 1
    iget-object p1, p0, LH/E;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p1, LT/k;

    .line 4
    .line 5
    iget p1, p1, LT/k;->a:I

    .line 6
    .line 7
    int-to-long p1, p1

    .line 8
    return-wide p1
.end method

.method public x([BIIZ)Z
    .locals 1

    .line 1
    iget-object v0, p0, LH/E;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LT/p;

    .line 4
    .line 5
    invoke-interface {v0, p1, p2, p3, p4}, LT/p;->x([BIIZ)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public y(JJ)J
    .locals 0

    .line 1
    iget-object p1, p0, LH/E;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p1, LT/k;

    .line 4
    .line 5
    iget p1, p1, LT/k;->a:I

    .line 6
    .line 7
    int-to-long p1, p1

    .line 8
    return-wide p1
.end method

.method public z()J
    .locals 4

    .line 1
    iget-object v0, p0, LH/E;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LT/p;

    .line 4
    .line 5
    invoke-interface {v0}, LT/p;->z()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    iget-wide v2, p0, LH/E;->j:J

    .line 10
    .line 11
    sub-long/2addr v0, v2

    .line 12
    return-wide v0
.end method
