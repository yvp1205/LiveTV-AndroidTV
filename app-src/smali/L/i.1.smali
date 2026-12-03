.class public final LL/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LL/I;
.implements LA/g;


# instance fields
.field public final a:Ljava/lang/Object;

.field public b:LA/f;

.field public c:LA/f;

.field public final synthetic d:LL/k;


# direct methods
.method public constructor <init>(LL/k;Ljava/lang/Object;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LL/i;->d:LL/k;

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p1, v0}, LL/a;->a(LL/C;)LA/f;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iput-object v1, p0, LL/i;->b:LA/f;

    .line 12
    .line 13
    iget-object p1, p1, LL/a;->m:LA/f;

    .line 14
    .line 15
    new-instance v1, LA/f;

    .line 16
    .line 17
    iget-object p1, p1, LA/f;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-direct {v1, p1, v2, v0}, LA/f;-><init>(Ljava/util/concurrent/CopyOnWriteArrayList;ILL/C;)V

    .line 21
    .line 22
    .line 23
    iput-object v1, p0, LL/i;->c:LA/f;

    .line 24
    .line 25
    iput-object p2, p0, LL/i;->a:Ljava/lang/Object;

    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public final A(ILL/C;LI/g;)V
    .locals 2

    .line 1
    invoke-virtual {p0, p1, p2}, LL/i;->a(ILL/C;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, LL/i;->b:LA/f;

    .line 8
    .line 9
    invoke-virtual {p0, p3, p2}, LL/i;->b(LI/g;LL/C;)LI/g;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    iget-object p3, p1, LA/f;->b:LL/C;

    .line 14
    .line 15
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    new-instance v0, LL/E;

    .line 19
    .line 20
    const/4 v1, 0x3

    .line 21
    invoke-direct {v0, p1, p3, p2, v1}, LL/E;-><init>(LA/f;Ljava/lang/Object;LI/g;I)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, v0}, LA/f;->a(Lr/c;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method

.method public final B(ILL/C;LI/g;)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1, p2}, LL/i;->a(ILL/C;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, LL/i;->b:LA/f;

    .line 8
    .line 9
    invoke-virtual {p0, p3, p2}, LL/i;->b(LI/g;LL/C;)LI/g;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    new-instance p3, LL/F;

    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    invoke-direct {p3, v0, p1, p2}, LL/F;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1, p3}, LA/f;->a(Lr/c;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public final a(ILL/C;)Z
    .locals 3

    .line 1
    iget-object v0, p0, LL/i;->a:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, LL/i;->d:LL/k;

    .line 4
    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    invoke-virtual {v1, v0, p2}, LL/k;->w(Ljava/lang/Object;LL/C;)LL/C;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    if-nez p2, :cond_1

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    return p1

    .line 15
    :cond_0
    const/4 p2, 0x0

    .line 16
    :cond_1
    invoke-virtual {v1, p1, v0}, LL/k;->y(ILjava/lang/Object;)I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    iget-object v0, p0, LL/i;->b:LA/f;

    .line 21
    .line 22
    iget v2, v0, LA/f;->a:I

    .line 23
    .line 24
    if-ne v2, p1, :cond_2

    .line 25
    .line 26
    iget-object v0, v0, LA/f;->b:LL/C;

    .line 27
    .line 28
    sget v2, Lr/w;->a:I

    .line 29
    .line 30
    invoke-static {v0, p2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-nez v0, :cond_3

    .line 35
    .line 36
    :cond_2
    iget-object v0, v1, LL/a;->l:LA/f;

    .line 37
    .line 38
    new-instance v2, LA/f;

    .line 39
    .line 40
    iget-object v0, v0, LA/f;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 41
    .line 42
    invoke-direct {v2, v0, p1, p2}, LA/f;-><init>(Ljava/util/concurrent/CopyOnWriteArrayList;ILL/C;)V

    .line 43
    .line 44
    .line 45
    iput-object v2, p0, LL/i;->b:LA/f;

    .line 46
    .line 47
    :cond_3
    iget-object v0, p0, LL/i;->c:LA/f;

    .line 48
    .line 49
    iget v2, v0, LA/f;->a:I

    .line 50
    .line 51
    if-ne v2, p1, :cond_4

    .line 52
    .line 53
    iget-object v0, v0, LA/f;->b:LL/C;

    .line 54
    .line 55
    sget v2, Lr/w;->a:I

    .line 56
    .line 57
    invoke-static {v0, p2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-nez v0, :cond_5

    .line 62
    .line 63
    :cond_4
    iget-object v0, v1, LL/a;->m:LA/f;

    .line 64
    .line 65
    new-instance v1, LA/f;

    .line 66
    .line 67
    iget-object v0, v0, LA/f;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 68
    .line 69
    invoke-direct {v1, v0, p1, p2}, LA/f;-><init>(Ljava/util/concurrent/CopyOnWriteArrayList;ILL/C;)V

    .line 70
    .line 71
    .line 72
    iput-object v1, p0, LL/i;->c:LA/f;

    .line 73
    .line 74
    :cond_5
    const/4 p1, 0x1

    .line 75
    return p1
.end method

.method public final b(LI/g;LL/C;)LI/g;
    .locals 13

    .line 1
    iget-wide v0, p1, LI/g;->d:J

    .line 2
    .line 3
    iget-object p2, p0, LL/i;->d:LL/k;

    .line 4
    .line 5
    iget-object v2, p0, LL/i;->a:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-virtual {p2, v0, v1, v2}, LL/k;->x(JLjava/lang/Object;)J

    .line 8
    .line 9
    .line 10
    move-result-wide v9

    .line 11
    iget-wide v3, p1, LI/g;->e:J

    .line 12
    .line 13
    invoke-virtual {p2, v3, v4, v2}, LL/k;->x(JLjava/lang/Object;)J

    .line 14
    .line 15
    .line 16
    move-result-wide v11

    .line 17
    cmp-long p2, v9, v0

    .line 18
    .line 19
    if-nez p2, :cond_0

    .line 20
    .line 21
    cmp-long p2, v11, v3

    .line 22
    .line 23
    if-nez p2, :cond_0

    .line 24
    .line 25
    return-object p1

    .line 26
    :cond_0
    new-instance v3, LI/g;

    .line 27
    .line 28
    iget v4, p1, LI/g;->a:I

    .line 29
    .line 30
    iget v5, p1, LI/g;->b:I

    .line 31
    .line 32
    iget-object p2, p1, LI/g;->f:Ljava/lang/Object;

    .line 33
    .line 34
    move-object v6, p2

    .line 35
    check-cast v6, Lo/n;

    .line 36
    .line 37
    iget v7, p1, LI/g;->c:I

    .line 38
    .line 39
    iget-object v8, p1, LI/g;->g:Ljava/lang/Object;

    .line 40
    .line 41
    invoke-direct/range {v3 .. v12}, LI/g;-><init>(IILo/n;ILjava/lang/Object;JJ)V

    .line 42
    .line 43
    .line 44
    return-object v3
.end method

.method public final g(ILL/C;LL/u;LI/g;Ljava/io/IOException;Z)V
    .locals 6

    .line 1
    invoke-virtual {p0, p1, p2}, LL/i;->a(ILL/C;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, LL/i;->b:LA/f;

    .line 8
    .line 9
    invoke-virtual {p0, p4, p2}, LL/i;->b(LI/g;LL/C;)LI/g;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    new-instance v0, LL/G;

    .line 17
    .line 18
    move-object v2, p3

    .line 19
    move-object v4, p5

    .line 20
    move v5, p6

    .line 21
    invoke-direct/range {v0 .. v5}, LL/G;-><init>(LA/f;LL/u;LI/g;Ljava/io/IOException;Z)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1, v0}, LA/f;->a(Lr/c;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method

.method public final r(ILL/C;LL/u;LI/g;)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1, p2}, LL/i;->a(ILL/C;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, LL/i;->b:LA/f;

    .line 8
    .line 9
    invoke-virtual {p0, p4, p2}, LL/i;->b(LI/g;LL/C;)LI/g;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    new-instance p4, LL/E;

    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    invoke-direct {p4, p1, p3, p2, v0}, LL/E;-><init>(LA/f;Ljava/lang/Object;LI/g;I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1, p4}, LA/f;->a(Lr/c;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public final s(ILL/C;LL/u;LI/g;)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1, p2}, LL/i;->a(ILL/C;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, LL/i;->b:LA/f;

    .line 8
    .line 9
    invoke-virtual {p0, p4, p2}, LL/i;->b(LI/g;LL/C;)LI/g;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    new-instance p4, LL/E;

    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    invoke-direct {p4, p1, p3, p2, v0}, LL/E;-><init>(LA/f;Ljava/lang/Object;LI/g;I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1, p4}, LA/f;->a(Lr/c;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public final u(ILL/C;LL/u;LI/g;)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1, p2}, LL/i;->a(ILL/C;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, LL/i;->b:LA/f;

    .line 8
    .line 9
    invoke-virtual {p0, p4, p2}, LL/i;->b(LI/g;LL/C;)LI/g;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    new-instance p4, LL/E;

    .line 17
    .line 18
    const/4 v0, 0x2

    .line 19
    invoke-direct {p4, p1, p3, p2, v0}, LL/E;-><init>(LA/f;Ljava/lang/Object;LI/g;I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1, p4}, LA/f;->a(Lr/c;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method
