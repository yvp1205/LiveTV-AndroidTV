.class public final Ll0/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LT/o;


# static fields
.field public static final e0:[B

.field public static final f0:[B

.field public static final g0:[B

.field public static final h0:[B

.field public static final i0:Ljava/util/UUID;

.field public static final j0:Ljava/util/Map;


# instance fields
.field public A:Z

.field public B:J

.field public C:J

.field public D:J

.field public E:LE/B;

.field public F:LE/B;

.field public G:Z

.field public H:Z

.field public I:I

.field public J:J

.field public K:J

.field public L:I

.field public M:I

.field public N:[I

.field public O:I

.field public P:I

.field public Q:I

.field public R:I

.field public S:Z

.field public T:J

.field public U:I

.field public V:I

.field public W:I

.field public X:Z

.field public Y:Z

.field public Z:Z

.field public final a:Ll0/b;

.field public a0:I

.field public final b:Ll0/e;

.field public b0:B

.field public final c:Landroid/util/SparseArray;

.field public c0:Z

.field public final d:Z

.field public d0:LT/q;

.field public final e:Z

.field public final f:Lq0/j;

.field public final g:Lr/o;

.field public final h:Lr/o;

.field public final i:Lr/o;

.field public final j:Lr/o;

.field public final k:Lr/o;

.field public final l:Lr/o;

.field public final m:Lr/o;

.field public final n:Lr/o;

.field public final o:Lr/o;

.field public final p:Lr/o;

.field public q:Ljava/nio/ByteBuffer;

.field public r:J

.field public s:J

.field public t:J

.field public u:J

.field public v:J

.field public w:Ll0/c;

.field public x:Z

.field public y:I

.field public z:J


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    const/16 v0, 0x20

    .line 2
    .line 3
    new-array v1, v0, [B

    .line 4
    .line 5
    fill-array-data v1, :array_0

    .line 6
    .line 7
    .line 8
    sput-object v1, Ll0/d;->e0:[B

    .line 9
    .line 10
    sget v1, Lr/w;->a:I

    .line 11
    .line 12
    sget-object v1, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 13
    .line 14
    const-string v2, "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text"

    .line 15
    .line 16
    invoke-virtual {v2, v1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    sput-object v1, Ll0/d;->f0:[B

    .line 21
    .line 22
    new-array v0, v0, [B

    .line 23
    .line 24
    fill-array-data v0, :array_1

    .line 25
    .line 26
    .line 27
    sput-object v0, Ll0/d;->g0:[B

    .line 28
    .line 29
    const/16 v0, 0x26

    .line 30
    .line 31
    new-array v0, v0, [B

    .line 32
    .line 33
    fill-array-data v0, :array_2

    .line 34
    .line 35
    .line 36
    sput-object v0, Ll0/d;->h0:[B

    .line 37
    .line 38
    new-instance v0, Ljava/util/UUID;

    .line 39
    .line 40
    const-wide v1, 0x100000000001000L

    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    const-wide v3, -0x7fffff55ffc7648fL    # -3.607411173533E-312

    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    invoke-direct {v0, v1, v2, v3, v4}, Ljava/util/UUID;-><init>(JJ)V

    .line 51
    .line 52
    .line 53
    sput-object v0, Ll0/d;->i0:Ljava/util/UUID;

    .line 54
    .line 55
    new-instance v0, Ljava/util/HashMap;

    .line 56
    .line 57
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 58
    .line 59
    .line 60
    const-string v1, "htc_video_rotA-090"

    .line 61
    .line 62
    const/16 v2, 0x5a

    .line 63
    .line 64
    const/4 v3, 0x0

    .line 65
    const-string v4, "htc_video_rotA-000"

    .line 66
    .line 67
    invoke-static {v3, v0, v4, v2, v1}, LB/z;->l(ILjava/util/HashMap;Ljava/lang/String;ILjava/lang/String;)V

    .line 68
    .line 69
    .line 70
    const-string v1, "htc_video_rotA-270"

    .line 71
    .line 72
    const/16 v2, 0x10e

    .line 73
    .line 74
    const/16 v3, 0xb4

    .line 75
    .line 76
    const-string v4, "htc_video_rotA-180"

    .line 77
    .line 78
    invoke-static {v3, v0, v4, v2, v1}, LB/z;->l(ILjava/util/HashMap;Ljava/lang/String;ILjava/lang/String;)V

    .line 79
    .line 80
    .line 81
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    sput-object v0, Ll0/d;->j0:Ljava/util/Map;

    .line 86
    .line 87
    return-void

    .line 88
    nop

    .line 89
    :array_0
    .array-data 1
        0x31t
        0xat
        0x30t
        0x30t
        0x3at
        0x30t
        0x30t
        0x3at
        0x30t
        0x30t
        0x2ct
        0x30t
        0x30t
        0x30t
        0x20t
        0x2dt
        0x2dt
        0x3et
        0x20t
        0x30t
        0x30t
        0x3at
        0x30t
        0x30t
        0x3at
        0x30t
        0x30t
        0x2ct
        0x30t
        0x30t
        0x30t
        0xat
    .end array-data

    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    :array_1
    .array-data 1
        0x44t
        0x69t
        0x61t
        0x6ct
        0x6ft
        0x67t
        0x75t
        0x65t
        0x3at
        0x20t
        0x30t
        0x3at
        0x30t
        0x30t
        0x3at
        0x30t
        0x30t
        0x3at
        0x30t
        0x30t
        0x2ct
        0x30t
        0x3at
        0x30t
        0x30t
        0x3at
        0x30t
        0x30t
        0x3at
        0x30t
        0x30t
        0x2ct
    .end array-data

    :array_2
    .array-data 1
        0x57t
        0x45t
        0x42t
        0x56t
        0x54t
        0x54t
        0xat
        0xat
        0x30t
        0x30t
        0x3at
        0x30t
        0x30t
        0x3at
        0x30t
        0x30t
        0x2et
        0x30t
        0x30t
        0x30t
        0x20t
        0x2dt
        0x2dt
        0x3et
        0x20t
        0x30t
        0x30t
        0x3at
        0x30t
        0x30t
        0x3at
        0x30t
        0x30t
        0x2et
        0x30t
        0x30t
        0x30t
        0xat
    .end array-data
.end method

.method public constructor <init>(Lq0/j;I)V
    .locals 5

    .line 1
    new-instance v0, Ll0/b;

    .line 2
    .line 3
    invoke-direct {v0}, Ll0/b;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    const-wide/16 v1, -0x1

    .line 10
    .line 11
    iput-wide v1, p0, Ll0/d;->s:J

    .line 12
    .line 13
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    iput-wide v3, p0, Ll0/d;->t:J

    .line 19
    .line 20
    iput-wide v3, p0, Ll0/d;->u:J

    .line 21
    .line 22
    iput-wide v3, p0, Ll0/d;->v:J

    .line 23
    .line 24
    iput-wide v1, p0, Ll0/d;->B:J

    .line 25
    .line 26
    iput-wide v1, p0, Ll0/d;->C:J

    .line 27
    .line 28
    iput-wide v3, p0, Ll0/d;->D:J

    .line 29
    .line 30
    iput-object v0, p0, Ll0/d;->a:Ll0/b;

    .line 31
    .line 32
    new-instance v1, Le1/b;

    .line 33
    .line 34
    const/16 v2, 0x13

    .line 35
    .line 36
    invoke-direct {v1, p0, v2}, Le1/b;-><init>(Ljava/lang/Object;I)V

    .line 37
    .line 38
    .line 39
    iput-object v1, v0, Ll0/b;->d:Le1/b;

    .line 40
    .line 41
    iput-object p1, p0, Ll0/d;->f:Lq0/j;

    .line 42
    .line 43
    and-int/lit8 p1, p2, 0x1

    .line 44
    .line 45
    const/4 v0, 0x0

    .line 46
    const/4 v1, 0x1

    .line 47
    if-nez p1, :cond_0

    .line 48
    .line 49
    move p1, v1

    .line 50
    goto :goto_0

    .line 51
    :cond_0
    move p1, v0

    .line 52
    :goto_0
    iput-boolean p1, p0, Ll0/d;->d:Z

    .line 53
    .line 54
    and-int/lit8 p1, p2, 0x2

    .line 55
    .line 56
    if-nez p1, :cond_1

    .line 57
    .line 58
    move v0, v1

    .line 59
    :cond_1
    iput-boolean v0, p0, Ll0/d;->e:Z

    .line 60
    .line 61
    new-instance p1, Ll0/e;

    .line 62
    .line 63
    invoke-direct {p1}, Ll0/e;-><init>()V

    .line 64
    .line 65
    .line 66
    iput-object p1, p0, Ll0/d;->b:Ll0/e;

    .line 67
    .line 68
    new-instance p1, Landroid/util/SparseArray;

    .line 69
    .line 70
    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    .line 71
    .line 72
    .line 73
    iput-object p1, p0, Ll0/d;->c:Landroid/util/SparseArray;

    .line 74
    .line 75
    new-instance p1, Lr/o;

    .line 76
    .line 77
    const/4 p2, 0x4

    .line 78
    invoke-direct {p1, p2}, Lr/o;-><init>(I)V

    .line 79
    .line 80
    .line 81
    iput-object p1, p0, Ll0/d;->i:Lr/o;

    .line 82
    .line 83
    new-instance p1, Lr/o;

    .line 84
    .line 85
    invoke-static {p2}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    const/4 v2, -0x1

    .line 90
    invoke-virtual {v0, v2}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->array()[B

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    invoke-direct {p1, v0}, Lr/o;-><init>([B)V

    .line 99
    .line 100
    .line 101
    iput-object p1, p0, Ll0/d;->j:Lr/o;

    .line 102
    .line 103
    new-instance p1, Lr/o;

    .line 104
    .line 105
    invoke-direct {p1, p2}, Lr/o;-><init>(I)V

    .line 106
    .line 107
    .line 108
    iput-object p1, p0, Ll0/d;->k:Lr/o;

    .line 109
    .line 110
    new-instance p1, Lr/o;

    .line 111
    .line 112
    sget-object v0, Ls/o;->a:[B

    .line 113
    .line 114
    invoke-direct {p1, v0}, Lr/o;-><init>([B)V

    .line 115
    .line 116
    .line 117
    iput-object p1, p0, Ll0/d;->g:Lr/o;

    .line 118
    .line 119
    new-instance p1, Lr/o;

    .line 120
    .line 121
    invoke-direct {p1, p2}, Lr/o;-><init>(I)V

    .line 122
    .line 123
    .line 124
    iput-object p1, p0, Ll0/d;->h:Lr/o;

    .line 125
    .line 126
    new-instance p1, Lr/o;

    .line 127
    .line 128
    invoke-direct {p1}, Lr/o;-><init>()V

    .line 129
    .line 130
    .line 131
    iput-object p1, p0, Ll0/d;->l:Lr/o;

    .line 132
    .line 133
    new-instance p1, Lr/o;

    .line 134
    .line 135
    invoke-direct {p1}, Lr/o;-><init>()V

    .line 136
    .line 137
    .line 138
    iput-object p1, p0, Ll0/d;->m:Lr/o;

    .line 139
    .line 140
    new-instance p1, Lr/o;

    .line 141
    .line 142
    const/16 p2, 0x8

    .line 143
    .line 144
    invoke-direct {p1, p2}, Lr/o;-><init>(I)V

    .line 145
    .line 146
    .line 147
    iput-object p1, p0, Ll0/d;->n:Lr/o;

    .line 148
    .line 149
    new-instance p1, Lr/o;

    .line 150
    .line 151
    invoke-direct {p1}, Lr/o;-><init>()V

    .line 152
    .line 153
    .line 154
    iput-object p1, p0, Ll0/d;->o:Lr/o;

    .line 155
    .line 156
    new-instance p1, Lr/o;

    .line 157
    .line 158
    invoke-direct {p1}, Lr/o;-><init>()V

    .line 159
    .line 160
    .line 161
    iput-object p1, p0, Ll0/d;->p:Lr/o;

    .line 162
    .line 163
    new-array p1, v1, [I

    .line 164
    .line 165
    iput-object p1, p0, Ll0/d;->N:[I

    .line 166
    .line 167
    return-void
.end method

.method public static h(JJLjava/lang/String;)[B
    .locals 7

    .line 1
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    cmp-long v0, p0, v0

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    invoke-static {v0}, Lr/k;->c(Z)V

    .line 14
    .line 15
    .line 16
    const-wide v0, 0xd693a400L

    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    div-long v2, p0, v0

    .line 22
    .line 23
    long-to-int v2, v2

    .line 24
    int-to-long v3, v2

    .line 25
    mul-long/2addr v3, v0

    .line 26
    sub-long/2addr p0, v3

    .line 27
    const-wide/32 v0, 0x3938700

    .line 28
    .line 29
    .line 30
    div-long v3, p0, v0

    .line 31
    .line 32
    long-to-int v3, v3

    .line 33
    int-to-long v4, v3

    .line 34
    mul-long/2addr v4, v0

    .line 35
    sub-long/2addr p0, v4

    .line 36
    const-wide/32 v0, 0xf4240

    .line 37
    .line 38
    .line 39
    div-long v4, p0, v0

    .line 40
    .line 41
    long-to-int v4, v4

    .line 42
    int-to-long v5, v4

    .line 43
    mul-long/2addr v5, v0

    .line 44
    sub-long/2addr p0, v5

    .line 45
    div-long/2addr p0, p2

    .line 46
    long-to-int p0, p0

    .line 47
    sget-object p1, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 48
    .line 49
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 54
    .line 55
    .line 56
    move-result-object p3

    .line 57
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    filled-new-array {p2, p3, v0, p0}, [Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    invoke-static {p1, p4, p0}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    sget p1, Lr/w;->a:I

    .line 74
    .line 75
    sget-object p1, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 76
    .line 77
    invoke-virtual {p0, p1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    return-object p0
.end method


# virtual methods
.method public final a(JJ)V
    .locals 0

    .line 1
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    iput-wide p1, p0, Ll0/d;->D:J

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    iput p1, p0, Ll0/d;->I:I

    .line 10
    .line 11
    iget-object p2, p0, Ll0/d;->a:Ll0/b;

    .line 12
    .line 13
    iput p1, p2, Ll0/b;->e:I

    .line 14
    .line 15
    iget-object p3, p2, Ll0/b;->b:Ljava/util/ArrayDeque;

    .line 16
    .line 17
    invoke-virtual {p3}, Ljava/util/ArrayDeque;->clear()V

    .line 18
    .line 19
    .line 20
    iget-object p2, p2, Ll0/b;->c:Ll0/e;

    .line 21
    .line 22
    iput p1, p2, Ll0/e;->b:I

    .line 23
    .line 24
    iput p1, p2, Ll0/e;->c:I

    .line 25
    .line 26
    iget-object p2, p0, Ll0/d;->b:Ll0/e;

    .line 27
    .line 28
    iput p1, p2, Ll0/e;->b:I

    .line 29
    .line 30
    iput p1, p2, Ll0/e;->c:I

    .line 31
    .line 32
    invoke-virtual {p0}, Ll0/d;->k()V

    .line 33
    .line 34
    .line 35
    move p2, p1

    .line 36
    :goto_0
    iget-object p3, p0, Ll0/d;->c:Landroid/util/SparseArray;

    .line 37
    .line 38
    invoke-virtual {p3}, Landroid/util/SparseArray;->size()I

    .line 39
    .line 40
    .line 41
    move-result p4

    .line 42
    if-ge p2, p4, :cond_1

    .line 43
    .line 44
    invoke-virtual {p3, p2}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p3

    .line 48
    check-cast p3, Ll0/c;

    .line 49
    .line 50
    iget-object p3, p3, Ll0/c;->U:LT/J;

    .line 51
    .line 52
    if-eqz p3, :cond_0

    .line 53
    .line 54
    iput-boolean p1, p3, LT/J;->b:Z

    .line 55
    .line 56
    iput p1, p3, LT/J;->c:I

    .line 57
    .line 58
    :cond_0
    add-int/lit8 p2, p2, 0x1

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_1
    return-void
.end method

.method public final b(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Ll0/d;->E:LE/B;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Ll0/d;->F:LE/B;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    const-string v1, "Element "

    .line 13
    .line 14
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string p1, " must be in a Cues"

    .line 21
    .line 22
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    const/4 v0, 0x0

    .line 30
    invoke-static {v0, p1}, Lo/D;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lo/D;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    throw p1
.end method

.method public final c(LT/q;)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Ll0/d;->e:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LC/p;

    .line 6
    .line 7
    iget-object v1, p0, Ll0/d;->f:Lq0/j;

    .line 8
    .line 9
    invoke-direct {v0, p1, v1}, LC/p;-><init>(LT/q;Lq0/j;)V

    .line 10
    .line 11
    .line 12
    move-object p1, v0

    .line 13
    :cond_0
    iput-object p1, p0, Ll0/d;->d0:LT/q;

    .line 14
    .line 15
    return-void
.end method

.method public final d(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Ll0/d;->w:Ll0/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    const-string v1, "Element "

    .line 9
    .line 10
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string p1, " must be in a TrackEntry"

    .line 17
    .line 18
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    const/4 v0, 0x0

    .line 26
    invoke-static {v0, p1}, Lo/D;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lo/D;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    throw p1
.end method

.method public final f(Ll0/c;JIII)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v1, Ll0/c;->U:LT/J;

    .line 6
    .line 7
    const/4 v9, 0x1

    .line 8
    if-eqz v2, :cond_0

    .line 9
    .line 10
    move-object v3, v2

    .line 11
    iget-object v2, v1, Ll0/c;->Y:LT/I;

    .line 12
    .line 13
    iget-object v8, v1, Ll0/c;->j:LT/H;

    .line 14
    .line 15
    move/from16 v5, p4

    .line 16
    .line 17
    move/from16 v6, p5

    .line 18
    .line 19
    move/from16 v7, p6

    .line 20
    .line 21
    move-object v1, v3

    .line 22
    move-wide/from16 v3, p2

    .line 23
    .line 24
    invoke-virtual/range {v1 .. v8}, LT/J;->b(LT/I;JIIILT/H;)V

    .line 25
    .line 26
    .line 27
    goto/16 :goto_7

    .line 28
    .line 29
    :cond_0
    iget-object v2, v1, Ll0/c;->b:Ljava/lang/String;

    .line 30
    .line 31
    const-string v3, "S_TEXT/UTF8"

    .line 32
    .line 33
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    const/4 v4, 0x2

    .line 38
    const-string v5, "S_TEXT/WEBVTT"

    .line 39
    .line 40
    const-string v6, "S_TEXT/ASS"

    .line 41
    .line 42
    const/4 v7, 0x0

    .line 43
    if-nez v2, :cond_1

    .line 44
    .line 45
    iget-object v2, v1, Ll0/c;->b:Ljava/lang/String;

    .line 46
    .line 47
    invoke-virtual {v6, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    if-nez v2, :cond_1

    .line 52
    .line 53
    iget-object v2, v1, Ll0/c;->b:Ljava/lang/String;

    .line 54
    .line 55
    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    if-eqz v2, :cond_3

    .line 60
    .line 61
    :cond_1
    iget v2, v0, Ll0/d;->M:I

    .line 62
    .line 63
    const-string v8, "MatroskaExtractor"

    .line 64
    .line 65
    if-le v2, v9, :cond_2

    .line 66
    .line 67
    const-string v2, "Skipping subtitle sample in laced block."

    .line 68
    .line 69
    invoke-static {v8, v2}, Lr/k;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_2
    iget-wide v10, v0, Ll0/d;->K:J

    .line 74
    .line 75
    const-wide v12, -0x7fffffffffffffffL    # -4.9E-324

    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    cmp-long v2, v10, v12

    .line 81
    .line 82
    if-nez v2, :cond_4

    .line 83
    .line 84
    const-string v2, "Skipping subtitle sample with no duration."

    .line 85
    .line 86
    invoke-static {v8, v2}, Lr/k;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    :cond_3
    :goto_0
    move/from16 v2, p5

    .line 90
    .line 91
    goto/16 :goto_5

    .line 92
    .line 93
    :cond_4
    iget-object v2, v1, Ll0/c;->b:Ljava/lang/String;

    .line 94
    .line 95
    iget-object v8, v0, Ll0/d;->m:Lr/o;

    .line 96
    .line 97
    iget-object v12, v8, Lr/o;->a:[B

    .line 98
    .line 99
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 100
    .line 101
    .line 102
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 103
    .line 104
    .line 105
    move-result v13

    .line 106
    const/4 v14, -0x1

    .line 107
    sparse-switch v13, :sswitch_data_0

    .line 108
    .line 109
    .line 110
    goto :goto_1

    .line 111
    :sswitch_0
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result v2

    .line 115
    if-nez v2, :cond_5

    .line 116
    .line 117
    goto :goto_1

    .line 118
    :cond_5
    move v14, v4

    .line 119
    goto :goto_1

    .line 120
    :sswitch_1
    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-result v2

    .line 124
    if-nez v2, :cond_6

    .line 125
    .line 126
    goto :goto_1

    .line 127
    :cond_6
    move v14, v9

    .line 128
    goto :goto_1

    .line 129
    :sswitch_2
    invoke-virtual {v2, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    move-result v2

    .line 133
    if-nez v2, :cond_7

    .line 134
    .line 135
    goto :goto_1

    .line 136
    :cond_7
    move v14, v7

    .line 137
    :goto_1
    const-wide/16 v2, 0x3e8

    .line 138
    .line 139
    packed-switch v14, :pswitch_data_0

    .line 140
    .line 141
    .line 142
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 143
    .line 144
    invoke-direct {v1}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 145
    .line 146
    .line 147
    throw v1

    .line 148
    :pswitch_0
    const-string v5, "%02d:%02d:%02d,%03d"

    .line 149
    .line 150
    invoke-static {v10, v11, v2, v3, v5}, Ll0/d;->h(JJLjava/lang/String;)[B

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    const/16 v3, 0x13

    .line 155
    .line 156
    goto :goto_2

    .line 157
    :pswitch_1
    const-string v5, "%02d:%02d:%02d.%03d"

    .line 158
    .line 159
    invoke-static {v10, v11, v2, v3, v5}, Ll0/d;->h(JJLjava/lang/String;)[B

    .line 160
    .line 161
    .line 162
    move-result-object v2

    .line 163
    const/16 v3, 0x19

    .line 164
    .line 165
    goto :goto_2

    .line 166
    :pswitch_2
    const-string v2, "%01d:%02d:%02d:%02d"

    .line 167
    .line 168
    const-wide/16 v5, 0x2710

    .line 169
    .line 170
    invoke-static {v10, v11, v5, v6, v2}, Ll0/d;->h(JJLjava/lang/String;)[B

    .line 171
    .line 172
    .line 173
    move-result-object v2

    .line 174
    const/16 v3, 0x15

    .line 175
    .line 176
    :goto_2
    array-length v5, v2

    .line 177
    invoke-static {v2, v7, v12, v3, v5}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 178
    .line 179
    .line 180
    iget v2, v8, Lr/o;->b:I

    .line 181
    .line 182
    :goto_3
    iget v3, v8, Lr/o;->c:I

    .line 183
    .line 184
    if-ge v2, v3, :cond_9

    .line 185
    .line 186
    iget-object v3, v8, Lr/o;->a:[B

    .line 187
    .line 188
    aget-byte v3, v3, v2

    .line 189
    .line 190
    if-nez v3, :cond_8

    .line 191
    .line 192
    invoke-virtual {v8, v2}, Lr/o;->F(I)V

    .line 193
    .line 194
    .line 195
    goto :goto_4

    .line 196
    :cond_8
    add-int/lit8 v2, v2, 0x1

    .line 197
    .line 198
    goto :goto_3

    .line 199
    :cond_9
    :goto_4
    iget-object v2, v1, Ll0/c;->Y:LT/I;

    .line 200
    .line 201
    iget v3, v8, Lr/o;->c:I

    .line 202
    .line 203
    invoke-interface {v2, v8, v3, v7}, LT/I;->c(Lr/o;II)V

    .line 204
    .line 205
    .line 206
    iget v2, v8, Lr/o;->c:I

    .line 207
    .line 208
    add-int v2, p5, v2

    .line 209
    .line 210
    :goto_5
    const/high16 v3, 0x10000000

    .line 211
    .line 212
    and-int v3, p4, v3

    .line 213
    .line 214
    if-eqz v3, :cond_b

    .line 215
    .line 216
    iget v3, v0, Ll0/d;->M:I

    .line 217
    .line 218
    iget-object v5, v0, Ll0/d;->p:Lr/o;

    .line 219
    .line 220
    if-le v3, v9, :cond_a

    .line 221
    .line 222
    invoke-virtual {v5, v7}, Lr/o;->D(I)V

    .line 223
    .line 224
    .line 225
    goto :goto_6

    .line 226
    :cond_a
    iget v3, v5, Lr/o;->c:I

    .line 227
    .line 228
    iget-object v6, v1, Ll0/c;->Y:LT/I;

    .line 229
    .line 230
    invoke-interface {v6, v5, v3, v4}, LT/I;->c(Lr/o;II)V

    .line 231
    .line 232
    .line 233
    add-int/2addr v2, v3

    .line 234
    :cond_b
    :goto_6
    move v14, v2

    .line 235
    iget-object v10, v1, Ll0/c;->Y:LT/I;

    .line 236
    .line 237
    iget-object v1, v1, Ll0/c;->j:LT/H;

    .line 238
    .line 239
    move-wide/from16 v11, p2

    .line 240
    .line 241
    move/from16 v13, p4

    .line 242
    .line 243
    move/from16 v15, p6

    .line 244
    .line 245
    move-object/from16 v16, v1

    .line 246
    .line 247
    invoke-interface/range {v10 .. v16}, LT/I;->d(JIIILT/H;)V

    .line 248
    .line 249
    .line 250
    :goto_7
    iput-boolean v9, v0, Ll0/d;->H:Z

    .line 251
    .line 252
    return-void

    .line 253
    :sswitch_data_0
    .sparse-switch
        0x2c0618eb -> :sswitch_2
        0x3e4ca2d8 -> :sswitch_1
        0x54c61e47 -> :sswitch_0
    .end sparse-switch

    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final g(LT/p;)Z
    .locals 16

    .line 1
    new-instance v0, LE/B;

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-direct {v0, v1, v2}, LE/B;-><init>(IZ)V

    .line 6
    .line 7
    .line 8
    iget-object v1, v0, LE/B;->k:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v1, Lr/o;

    .line 11
    .line 12
    move-object/from16 v2, p1

    .line 13
    .line 14
    check-cast v2, LT/l;

    .line 15
    .line 16
    iget-wide v3, v2, LT/l;->l:J

    .line 17
    .line 18
    const-wide/16 v5, -0x1

    .line 19
    .line 20
    cmp-long v5, v3, v5

    .line 21
    .line 22
    const-wide/16 v6, 0x400

    .line 23
    .line 24
    if-eqz v5, :cond_1

    .line 25
    .line 26
    cmp-long v8, v3, v6

    .line 27
    .line 28
    if-lez v8, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    move-wide v6, v3

    .line 32
    :cond_1
    :goto_0
    long-to-int v6, v6

    .line 33
    iget-object v7, v1, Lr/o;->a:[B

    .line 34
    .line 35
    const/4 v8, 0x0

    .line 36
    const/4 v9, 0x4

    .line 37
    invoke-virtual {v2, v7, v8, v9, v8}, LT/l;->x([BIIZ)Z

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1}, Lr/o;->w()J

    .line 41
    .line 42
    .line 43
    move-result-wide v10

    .line 44
    iput v9, v0, LE/B;->j:I

    .line 45
    .line 46
    :goto_1
    const-wide/32 v12, 0x1a45dfa3

    .line 47
    .line 48
    .line 49
    cmp-long v7, v10, v12

    .line 50
    .line 51
    const/4 v9, 0x1

    .line 52
    if-eqz v7, :cond_3

    .line 53
    .line 54
    iget v7, v0, LE/B;->j:I

    .line 55
    .line 56
    add-int/2addr v7, v9

    .line 57
    iput v7, v0, LE/B;->j:I

    .line 58
    .line 59
    if-ne v7, v6, :cond_2

    .line 60
    .line 61
    goto :goto_3

    .line 62
    :cond_2
    iget-object v7, v1, Lr/o;->a:[B

    .line 63
    .line 64
    invoke-virtual {v2, v7, v8, v9, v8}, LT/l;->x([BIIZ)Z

    .line 65
    .line 66
    .line 67
    const/16 v7, 0x8

    .line 68
    .line 69
    shl-long v9, v10, v7

    .line 70
    .line 71
    const-wide/16 v11, -0x100

    .line 72
    .line 73
    and-long/2addr v9, v11

    .line 74
    iget-object v7, v1, Lr/o;->a:[B

    .line 75
    .line 76
    aget-byte v7, v7, v8

    .line 77
    .line 78
    and-int/lit16 v7, v7, 0xff

    .line 79
    .line 80
    int-to-long v11, v7

    .line 81
    or-long v10, v9, v11

    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_3
    invoke-virtual {v0, v2}, LE/B;->i(LT/l;)J

    .line 85
    .line 86
    .line 87
    move-result-wide v6

    .line 88
    iget v1, v0, LE/B;->j:I

    .line 89
    .line 90
    int-to-long v10, v1

    .line 91
    const-wide/high16 v12, -0x8000000000000000L

    .line 92
    .line 93
    cmp-long v1, v6, v12

    .line 94
    .line 95
    if-eqz v1, :cond_8

    .line 96
    .line 97
    if-eqz v5, :cond_4

    .line 98
    .line 99
    add-long v14, v10, v6

    .line 100
    .line 101
    cmp-long v1, v14, v3

    .line 102
    .line 103
    if-ltz v1, :cond_4

    .line 104
    .line 105
    goto :goto_3

    .line 106
    :cond_4
    :goto_2
    iget v1, v0, LE/B;->j:I

    .line 107
    .line 108
    int-to-long v3, v1

    .line 109
    add-long v14, v10, v6

    .line 110
    .line 111
    cmp-long v1, v3, v14

    .line 112
    .line 113
    if-gez v1, :cond_7

    .line 114
    .line 115
    invoke-virtual {v0, v2}, LE/B;->i(LT/l;)J

    .line 116
    .line 117
    .line 118
    move-result-wide v3

    .line 119
    cmp-long v1, v3, v12

    .line 120
    .line 121
    if-nez v1, :cond_5

    .line 122
    .line 123
    goto :goto_3

    .line 124
    :cond_5
    invoke-virtual {v0, v2}, LE/B;->i(LT/l;)J

    .line 125
    .line 126
    .line 127
    move-result-wide v3

    .line 128
    const-wide/16 v14, 0x0

    .line 129
    .line 130
    cmp-long v1, v3, v14

    .line 131
    .line 132
    if-ltz v1, :cond_8

    .line 133
    .line 134
    const-wide/32 v14, 0x7fffffff

    .line 135
    .line 136
    .line 137
    cmp-long v5, v3, v14

    .line 138
    .line 139
    if-lez v5, :cond_6

    .line 140
    .line 141
    goto :goto_3

    .line 142
    :cond_6
    if-eqz v1, :cond_4

    .line 143
    .line 144
    long-to-int v1, v3

    .line 145
    invoke-virtual {v2, v1, v8}, LT/l;->a(IZ)Z

    .line 146
    .line 147
    .line 148
    iget v3, v0, LE/B;->j:I

    .line 149
    .line 150
    add-int/2addr v3, v1

    .line 151
    iput v3, v0, LE/B;->j:I

    .line 152
    .line 153
    goto :goto_2

    .line 154
    :cond_7
    if-nez v1, :cond_8

    .line 155
    .line 156
    return v9

    .line 157
    :cond_8
    :goto_3
    return v8
.end method

.method public final i(LT/p;LT/s;)I
    .locals 43

    move-object/from16 v0, p0

    const/4 v3, 0x0

    .line 1
    iput-boolean v3, v0, Ll0/d;->H:Z

    const/4 v5, 0x1

    :goto_0
    const/4 v6, -0x1

    if-eqz v5, :cond_b4

    .line 2
    iget-boolean v7, v0, Ll0/d;->H:Z

    if-nez v7, :cond_b4

    .line 3
    iget-object v7, v0, Ll0/d;->a:Ll0/b;

    iget-object v8, v7, Ll0/b;->c:Ll0/e;

    .line 4
    iget-object v9, v7, Ll0/b;->b:Ljava/util/ArrayDeque;

    iget-object v5, v7, Ll0/b;->d:Le1/b;

    invoke-static {v5}, Lr/k;->h(Ljava/lang/Object;)V

    .line 5
    :goto_1
    invoke-virtual {v9}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ll0/a;

    const-wide/16 v17, 0x0

    const-wide/16 v20, -0x1

    const v11, 0x1654ae6b

    const v15, 0x1549a966

    const/16 v10, 0x4dbb

    const/16 v13, 0xae

    const/16 v22, 0x8

    const/16 v14, 0xa0

    const/high16 v24, -0x40800000    # -1.0f

    const v3, 0x1c53bb6b

    if-eqz v5, :cond_86

    .line 6
    invoke-interface/range {p1 .. p1}, LT/p;->getPosition()J

    move-result-wide v25

    .line 7
    iget-wide v4, v5, Ll0/a;->b:J

    cmp-long v4, v25, v4

    if-ltz v4, :cond_86

    .line 8
    iget-object v4, v7, Ll0/b;->d:Le1/b;

    invoke-virtual {v9}, Ljava/util/ArrayDeque;->pop()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ll0/a;

    .line 9
    iget v5, v5, Ll0/a;->a:I

    .line 10
    iget-object v4, v4, Le1/b;->k:Ljava/lang/Object;

    check-cast v4, Ll0/d;

    .line 11
    iget-object v7, v4, Ll0/d;->c:Landroid/util/SparseArray;

    .line 12
    iget-object v8, v4, Ll0/d;->d0:LT/q;

    invoke-static {v8}, Lr/k;->h(Ljava/lang/Object;)V

    .line 13
    const-string v8, "A_OPUS"

    if-eq v5, v14, :cond_80

    const-string v9, "MatroskaExtractor"

    if-eq v5, v13, :cond_13

    if-eq v5, v10, :cond_11

    const/16 v6, 0x6240

    if-eq v5, v6, :cond_f

    const/16 v6, 0x6d80

    if-eq v5, v6, :cond_d

    const-wide v13, -0x7fffffffffffffffL    # -4.9E-324

    if-eq v5, v15, :cond_b

    if-eq v5, v11, :cond_9

    if-eq v5, v3, :cond_0

    goto/16 :goto_31

    .line 14
    :cond_0
    iget-boolean v3, v4, Ll0/d;->x:Z

    if-nez v3, :cond_7

    .line 15
    iget-object v3, v4, Ll0/d;->d0:LT/q;

    iget-object v5, v4, Ll0/d;->E:LE/B;

    iget-object v6, v4, Ll0/d;->F:LE/B;

    .line 16
    iget-wide v7, v4, Ll0/d;->s:J

    cmp-long v7, v7, v20

    if-eqz v7, :cond_6

    iget-wide v7, v4, Ll0/d;->v:J

    cmp-long v7, v7, v13

    if-eqz v7, :cond_6

    if-eqz v5, :cond_6

    .line 17
    iget v7, v5, LE/B;->j:I

    if-eqz v7, :cond_6

    if-eqz v6, :cond_6

    .line 18
    iget v8, v6, LE/B;->j:I

    if-eq v8, v7, :cond_1

    goto/16 :goto_6

    .line 19
    :cond_1
    new-array v8, v7, [I

    .line 20
    new-array v10, v7, [J

    .line 21
    new-array v11, v7, [J

    .line 22
    new-array v13, v7, [J

    const/4 v14, 0x0

    :goto_2
    if-ge v14, v7, :cond_2

    .line 23
    invoke-virtual {v5, v14}, LE/B;->f(I)J

    move-result-wide v15

    aput-wide v15, v13, v14

    move-object v15, v13

    .line 24
    iget-wide v12, v4, Ll0/d;->s:J

    invoke-virtual {v6, v14}, LE/B;->f(I)J

    move-result-wide v16

    add-long v16, v16, v12

    aput-wide v16, v10, v14

    add-int/lit8 v14, v14, 0x1

    move-object v13, v15

    goto :goto_2

    :cond_2
    move-object v15, v13

    const/4 v5, 0x0

    :goto_3
    add-int/lit8 v6, v7, -0x1

    if-ge v5, v6, :cond_3

    add-int/lit8 v6, v5, 0x1

    .line 25
    aget-wide v12, v10, v6

    aget-wide v16, v10, v5

    sub-long v12, v12, v16

    long-to-int v12, v12

    aput v12, v8, v5

    .line 26
    aget-wide v12, v15, v6

    aget-wide v16, v15, v5

    sub-long v12, v12, v16

    aput-wide v12, v11, v5

    move v5, v6

    goto :goto_3

    :cond_3
    move v5, v6

    :goto_4
    if-lez v5, :cond_4

    .line 27
    aget-wide v12, v15, v5

    move-wide/from16 v16, v12

    iget-wide v12, v4, Ll0/d;->v:J

    cmp-long v7, v16, v12

    if-lez v7, :cond_4

    add-int/lit8 v5, v5, -0x1

    goto :goto_4

    .line 28
    :cond_4
    iget-wide v12, v4, Ll0/d;->s:J

    move-wide/from16 v16, v12

    iget-wide v12, v4, Ll0/d;->r:J

    add-long v12, v16, v12

    aget-wide v16, v10, v5

    sub-long v12, v12, v16

    long-to-int v7, v12

    aput v7, v8, v5

    .line 29
    iget-wide v12, v4, Ll0/d;->v:J

    aget-wide v16, v15, v5

    sub-long v12, v12, v16

    aput-wide v12, v11, v5

    if-ge v5, v6, :cond_5

    .line 30
    const-string v6, "Discarding trailing cue points with timestamps greater than total duration"

    invoke-static {v9, v6}, Lr/k;->w(Ljava/lang/String;Ljava/lang/String;)V

    add-int/lit8 v5, v5, 0x1

    .line 31
    invoke-static {v8, v5}, Ljava/util/Arrays;->copyOf([II)[I

    move-result-object v8

    .line 32
    invoke-static {v10, v5}, Ljava/util/Arrays;->copyOf([JI)[J

    move-result-object v10

    .line 33
    invoke-static {v11, v5}, Ljava/util/Arrays;->copyOf([JI)[J

    move-result-object v11

    .line 34
    invoke-static {v15, v5}, Ljava/util/Arrays;->copyOf([JI)[J

    move-result-object v13

    goto :goto_5

    :cond_5
    move-object v13, v15

    .line 35
    :goto_5
    new-instance v5, LT/k;

    invoke-direct {v5, v8, v10, v11, v13}, LT/k;-><init>([I[J[J[J)V

    goto :goto_7

    .line 36
    :cond_6
    :goto_6
    new-instance v5, LT/t;

    iget-wide v6, v4, Ll0/d;->v:J

    invoke-direct {v5, v6, v7}, LT/t;-><init>(J)V

    .line 37
    :goto_7
    invoke-interface {v3, v5}, LT/q;->s(LT/C;)V

    const/4 v3, 0x1

    .line 38
    iput-boolean v3, v4, Ll0/d;->x:Z

    :cond_7
    const/4 v3, 0x0

    .line 39
    iput-object v3, v4, Ll0/d;->E:LE/B;

    .line 40
    iput-object v3, v4, Ll0/d;->F:LE/B;

    :cond_8
    :goto_8
    const/4 v1, 0x0

    goto/16 :goto_34

    :cond_9
    const/4 v3, 0x0

    .line 41
    invoke-virtual {v7}, Landroid/util/SparseArray;->size()I

    move-result v5

    if-eqz v5, :cond_a

    .line 42
    iget-object v3, v4, Ll0/d;->d0:LT/q;

    invoke-interface {v3}, LT/q;->k()V

    goto :goto_8

    .line 43
    :cond_a
    const-string v1, "No valid tracks were found"

    invoke-static {v3, v1}, Lo/D;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lo/D;

    move-result-object v1

    throw v1

    .line 44
    :cond_b
    iget-wide v5, v4, Ll0/d;->t:J

    cmp-long v3, v5, v13

    if-nez v3, :cond_c

    const-wide/32 v5, 0xf4240

    .line 45
    iput-wide v5, v4, Ll0/d;->t:J

    .line 46
    :cond_c
    iget-wide v5, v4, Ll0/d;->u:J

    cmp-long v3, v5, v13

    if-eqz v3, :cond_8

    .line 47
    invoke-virtual {v4, v5, v6}, Ll0/d;->l(J)J

    move-result-wide v5

    iput-wide v5, v4, Ll0/d;->v:J

    goto :goto_8

    .line 48
    :cond_d
    invoke-virtual {v4, v5}, Ll0/d;->d(I)V

    .line 49
    iget-object v3, v4, Ll0/d;->w:Ll0/c;

    iget-boolean v4, v3, Ll0/c;->h:Z

    if-eqz v4, :cond_8

    iget-object v3, v3, Ll0/c;->i:[B

    if-nez v3, :cond_e

    goto/16 :goto_31

    .line 50
    :cond_e
    const-string v1, "Combining encryption and compression is not supported"

    const/4 v3, 0x0

    invoke-static {v3, v1}, Lo/D;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lo/D;

    move-result-object v1

    throw v1

    .line 51
    :cond_f
    invoke-virtual {v4, v5}, Ll0/d;->d(I)V

    .line 52
    iget-object v3, v4, Ll0/d;->w:Ll0/c;

    iget-boolean v4, v3, Ll0/c;->h:Z

    if-eqz v4, :cond_8

    .line 53
    iget-object v4, v3, Ll0/c;->j:LT/H;

    if-eqz v4, :cond_10

    .line 54
    new-instance v5, Lo/k;

    new-instance v6, Lo/j;

    sget-object v7, Lo/e;->a:Ljava/util/UUID;

    const-string v8, "video/webm"

    iget-object v4, v4, LT/H;->b:[B

    const/4 v9, 0x0

    .line 55
    invoke-direct {v6, v7, v9, v8, v4}, Lo/j;-><init>(Ljava/util/UUID;Ljava/lang/String;Ljava/lang/String;[B)V

    .line 56
    filled-new-array {v6}, [Lo/j;

    move-result-object v4

    invoke-direct {v5, v4}, Lo/k;-><init>([Lo/j;)V

    iput-object v5, v3, Ll0/c;->l:Lo/k;

    goto :goto_8

    :cond_10
    const/4 v9, 0x0

    .line 57
    const-string v1, "Encrypted Track found but ContentEncKeyID was not found"

    invoke-static {v9, v1}, Lo/D;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lo/D;

    move-result-object v1

    throw v1

    .line 58
    :cond_11
    iget v5, v4, Ll0/d;->y:I

    if-eq v5, v6, :cond_12

    iget-wide v6, v4, Ll0/d;->z:J

    cmp-long v8, v6, v20

    if-eqz v8, :cond_12

    if-ne v5, v3, :cond_8

    .line 59
    iput-wide v6, v4, Ll0/d;->B:J

    goto/16 :goto_8

    .line 60
    :cond_12
    const-string v1, "Mandatory element SeekID or SeekPosition not found"

    const/4 v3, 0x0

    invoke-static {v3, v1}, Lo/D;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lo/D;

    move-result-object v1

    throw v1

    .line 61
    :cond_13
    iget-object v3, v4, Ll0/d;->w:Ll0/c;

    invoke-static {v3}, Lr/k;->h(Ljava/lang/Object;)V

    .line 62
    iget-object v5, v3, Ll0/c;->b:Ljava/lang/String;

    if-eqz v5, :cond_7f

    .line 63
    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    move-result v10

    const-string v11, "A_MPEG/L3"

    const-string v12, "A_MPEG/L2"

    const-string v13, "A_VORBIS"

    const-string v14, "A_TRUEHD"

    const-string v15, "A_MS/ACM"

    const-string v6, "V_MPEG4/ISO/SP"

    move/from16 v17, v10

    const-string v10, "V_MPEG4/ISO/AP"

    const/16 v28, 0x14

    sparse-switch v17, :sswitch_data_0

    :goto_9
    const/4 v2, -0x1

    goto/16 :goto_a

    :sswitch_0
    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v17

    if-nez v17, :cond_14

    goto :goto_9

    :cond_14
    const/16 v2, 0x20

    goto/16 :goto_a

    :sswitch_1
    const-string v2, "A_FLAC"

    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_15

    goto :goto_9

    :cond_15
    const/16 v2, 0x1f

    goto/16 :goto_a

    :sswitch_2
    const-string v2, "A_EAC3"

    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_16

    goto :goto_9

    :cond_16
    const/16 v2, 0x1e

    goto/16 :goto_a

    :sswitch_3
    const-string v2, "V_MPEG2"

    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_17

    goto :goto_9

    :cond_17
    const/16 v2, 0x1d

    goto/16 :goto_a

    :sswitch_4
    const-string v2, "S_TEXT/UTF8"

    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_18

    goto :goto_9

    :cond_18
    const/16 v2, 0x1c

    goto/16 :goto_a

    :sswitch_5
    const-string v2, "S_TEXT/WEBVTT"

    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_19

    goto :goto_9

    :cond_19
    const/16 v2, 0x1b

    goto/16 :goto_a

    :sswitch_6
    const-string v2, "V_MPEGH/ISO/HEVC"

    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1a

    goto :goto_9

    :cond_1a
    const/16 v2, 0x1a

    goto/16 :goto_a

    :sswitch_7
    const-string v2, "S_TEXT/ASS"

    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1b

    goto :goto_9

    :cond_1b
    const/16 v2, 0x19

    goto/16 :goto_a

    :sswitch_8
    const-string v2, "A_PCM/INT/LIT"

    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1c

    goto :goto_9

    :cond_1c
    const/16 v2, 0x18

    goto/16 :goto_a

    :sswitch_9
    const-string v2, "A_PCM/INT/BIG"

    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1d

    goto :goto_9

    :cond_1d
    const/16 v2, 0x17

    goto/16 :goto_a

    :sswitch_a
    const-string v2, "A_PCM/FLOAT/IEEE"

    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1e

    goto/16 :goto_9

    :cond_1e
    const/16 v2, 0x16

    goto/16 :goto_a

    :sswitch_b
    const-string v2, "A_DTS/EXPRESS"

    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1f

    goto/16 :goto_9

    :cond_1f
    const/16 v2, 0x15

    goto/16 :goto_a

    :sswitch_c
    const-string v2, "V_THEORA"

    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_20

    goto/16 :goto_9

    :cond_20
    move/from16 v2, v28

    goto/16 :goto_a

    :sswitch_d
    const-string v2, "S_HDMV/PGS"

    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_21

    goto/16 :goto_9

    :cond_21
    const/16 v2, 0x13

    goto/16 :goto_a

    :sswitch_e
    const-string v2, "V_VP9"

    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_22

    goto/16 :goto_9

    :cond_22
    const/16 v2, 0x12

    goto/16 :goto_a

    :sswitch_f
    const-string v2, "V_VP8"

    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_23

    goto/16 :goto_9

    :cond_23
    const/16 v2, 0x11

    goto/16 :goto_a

    :sswitch_10
    const-string v2, "V_AV1"

    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_24

    goto/16 :goto_9

    :cond_24
    const/16 v2, 0x10

    goto/16 :goto_a

    :sswitch_11
    const-string v2, "A_DTS"

    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_25

    goto/16 :goto_9

    :cond_25
    const/16 v2, 0xf

    goto/16 :goto_a

    :sswitch_12
    const-string v2, "A_AC3"

    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_26

    goto/16 :goto_9

    :cond_26
    const/16 v2, 0xe

    goto/16 :goto_a

    :sswitch_13
    const-string v2, "A_AAC"

    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_27

    goto/16 :goto_9

    :cond_27
    const/16 v2, 0xd

    goto/16 :goto_a

    :sswitch_14
    const-string v2, "A_DTS/LOSSLESS"

    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_28

    goto/16 :goto_9

    :cond_28
    const/16 v2, 0xc

    goto/16 :goto_a

    :sswitch_15
    const-string v2, "S_VOBSUB"

    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_29

    goto/16 :goto_9

    :cond_29
    const/16 v2, 0xb

    goto/16 :goto_a

    :sswitch_16
    const-string v2, "V_MPEG4/ISO/AVC"

    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2a

    goto/16 :goto_9

    :cond_2a
    const/16 v2, 0xa

    goto/16 :goto_a

    :sswitch_17
    const-string v2, "V_MPEG4/ISO/ASP"

    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2b

    goto/16 :goto_9

    :cond_2b
    const/16 v2, 0x9

    goto/16 :goto_a

    :sswitch_18
    const-string v2, "S_DVBSUB"

    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2c

    goto/16 :goto_9

    :cond_2c
    move/from16 v2, v22

    goto :goto_a

    :sswitch_19
    const-string v2, "V_MS/VFW/FOURCC"

    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2d

    goto/16 :goto_9

    :cond_2d
    const/4 v2, 0x7

    goto :goto_a

    :sswitch_1a
    invoke-virtual {v5, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2e

    goto/16 :goto_9

    :cond_2e
    const/4 v2, 0x6

    goto :goto_a

    :sswitch_1b
    invoke-virtual {v5, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2f

    goto/16 :goto_9

    :cond_2f
    const/4 v2, 0x5

    goto :goto_a

    :sswitch_1c
    invoke-virtual {v5, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_30

    goto/16 :goto_9

    :cond_30
    const/4 v2, 0x4

    goto :goto_a

    :sswitch_1d
    invoke-virtual {v5, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_31

    goto/16 :goto_9

    :cond_31
    const/4 v2, 0x3

    goto :goto_a

    :sswitch_1e
    invoke-virtual {v5, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_32

    goto/16 :goto_9

    :cond_32
    const/4 v2, 0x2

    goto :goto_a

    :sswitch_1f
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_33

    goto/16 :goto_9

    :cond_33
    const/4 v2, 0x1

    goto :goto_a

    :sswitch_20
    invoke-virtual {v5, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_34

    goto/16 :goto_9

    :cond_34
    const/4 v2, 0x0

    :goto_a
    packed-switch v2, :pswitch_data_0

    move-object v2, v4

    :goto_b
    const/4 v3, 0x0

    goto/16 :goto_30

    .line 64
    :pswitch_0
    iget-object v2, v4, Ll0/d;->d0:LT/q;

    iget v0, v3, Ll0/c;->c:I

    .line 65
    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    move-result v31

    sparse-switch v31, :sswitch_data_1

    :goto_c
    const/4 v15, -0x1

    goto/16 :goto_d

    :sswitch_21
    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_35

    goto :goto_c

    :cond_35
    const/16 v15, 0x20

    goto/16 :goto_d

    :sswitch_22
    const-string v6, "A_FLAC"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_36

    goto :goto_c

    :cond_36
    const/16 v15, 0x1f

    goto/16 :goto_d

    :sswitch_23
    const-string v6, "A_EAC3"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_37

    goto :goto_c

    :cond_37
    const/16 v15, 0x1e

    goto/16 :goto_d

    :sswitch_24
    const-string v6, "V_MPEG2"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_38

    goto :goto_c

    :cond_38
    const/16 v15, 0x1d

    goto/16 :goto_d

    :sswitch_25
    const-string v6, "S_TEXT/UTF8"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_39

    goto :goto_c

    :cond_39
    const/16 v15, 0x1c

    goto/16 :goto_d

    :sswitch_26
    const-string v6, "S_TEXT/WEBVTT"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_3a

    goto :goto_c

    :cond_3a
    const/16 v15, 0x1b

    goto/16 :goto_d

    :sswitch_27
    const-string v6, "V_MPEGH/ISO/HEVC"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_3b

    goto :goto_c

    :cond_3b
    const/16 v15, 0x1a

    goto/16 :goto_d

    :sswitch_28
    const-string v6, "S_TEXT/ASS"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_3c

    goto :goto_c

    :cond_3c
    const/16 v15, 0x19

    goto/16 :goto_d

    :sswitch_29
    const-string v6, "A_PCM/INT/LIT"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_3d

    goto :goto_c

    :cond_3d
    const/16 v15, 0x18

    goto/16 :goto_d

    :sswitch_2a
    const-string v6, "A_PCM/INT/BIG"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_3e

    goto :goto_c

    :cond_3e
    const/16 v15, 0x17

    goto/16 :goto_d

    :sswitch_2b
    const-string v6, "A_PCM/FLOAT/IEEE"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_3f

    goto/16 :goto_c

    :cond_3f
    const/16 v15, 0x16

    goto/16 :goto_d

    :sswitch_2c
    const-string v6, "A_DTS/EXPRESS"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_40

    goto/16 :goto_c

    :cond_40
    const/16 v15, 0x15

    goto/16 :goto_d

    :sswitch_2d
    const-string v6, "V_THEORA"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_41

    goto/16 :goto_c

    :cond_41
    move/from16 v15, v28

    goto/16 :goto_d

    :sswitch_2e
    const-string v6, "S_HDMV/PGS"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_42

    goto/16 :goto_c

    :cond_42
    const/16 v15, 0x13

    goto/16 :goto_d

    :sswitch_2f
    const-string v6, "V_VP9"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_43

    goto/16 :goto_c

    :cond_43
    const/16 v15, 0x12

    goto/16 :goto_d

    :sswitch_30
    const-string v6, "V_VP8"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_44

    goto/16 :goto_c

    :cond_44
    const/16 v15, 0x11

    goto/16 :goto_d

    :sswitch_31
    const-string v6, "V_AV1"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_45

    goto/16 :goto_c

    :cond_45
    const/16 v15, 0x10

    goto/16 :goto_d

    :sswitch_32
    const-string v6, "A_DTS"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_46

    goto/16 :goto_c

    :cond_46
    const/16 v15, 0xf

    goto/16 :goto_d

    :sswitch_33
    const-string v6, "A_AC3"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_47

    goto/16 :goto_c

    :cond_47
    const/16 v15, 0xe

    goto/16 :goto_d

    :sswitch_34
    const-string v6, "A_AAC"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_48

    goto/16 :goto_c

    :cond_48
    const/16 v15, 0xd

    goto/16 :goto_d

    :sswitch_35
    const-string v6, "A_DTS/LOSSLESS"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_49

    goto/16 :goto_c

    :cond_49
    const/16 v15, 0xc

    goto/16 :goto_d

    :sswitch_36
    const-string v6, "S_VOBSUB"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_4a

    goto/16 :goto_c

    :cond_4a
    const/16 v15, 0xb

    goto/16 :goto_d

    :sswitch_37
    const-string v6, "V_MPEG4/ISO/AVC"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_4b

    goto/16 :goto_c

    :cond_4b
    const/16 v15, 0xa

    goto/16 :goto_d

    :sswitch_38
    const-string v6, "V_MPEG4/ISO/ASP"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_4c

    goto/16 :goto_c

    :cond_4c
    const/16 v15, 0x9

    goto/16 :goto_d

    :sswitch_39
    const-string v6, "S_DVBSUB"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_4d

    goto/16 :goto_c

    :cond_4d
    move/from16 v15, v22

    goto :goto_d

    :sswitch_3a
    const-string v6, "V_MS/VFW/FOURCC"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_4e

    goto/16 :goto_c

    :cond_4e
    const/4 v15, 0x7

    goto :goto_d

    :sswitch_3b
    invoke-virtual {v5, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_4f

    goto/16 :goto_c

    :cond_4f
    const/4 v15, 0x6

    goto :goto_d

    :sswitch_3c
    invoke-virtual {v5, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_50

    goto/16 :goto_c

    :cond_50
    const/4 v15, 0x5

    goto :goto_d

    :sswitch_3d
    invoke-virtual {v5, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_51

    goto/16 :goto_c

    :cond_51
    const/4 v15, 0x4

    goto :goto_d

    :sswitch_3e
    invoke-virtual {v5, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_52

    goto/16 :goto_c

    :cond_52
    const/4 v15, 0x3

    goto :goto_d

    :sswitch_3f
    invoke-virtual {v5, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_53

    goto/16 :goto_c

    :cond_53
    const/4 v15, 0x2

    goto :goto_d

    :sswitch_40
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_54

    goto/16 :goto_c

    :cond_54
    const/4 v15, 0x1

    goto :goto_d

    :sswitch_41
    invoke-virtual {v5, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_55

    goto/16 :goto_c

    :cond_55
    const/4 v15, 0x0

    .line 66
    :goto_d
    const-string v8, "application/dvbsubs"

    const-string v10, "application/vobsub"

    const-string v11, "application/pgs"

    const-string v12, "video/x-unknown"

    const-string v13, "text/x-ssa"

    const-string v14, "text/vtt"

    const-string v6, "application/x-subrip"

    move/from16 v32, v0

    const-string v0, ". Setting mimeType to audio/x-unknown"

    const-string v33, "audio/raw"

    const-string v34, "audio/x-unknown"

    packed-switch v15, :pswitch_data_1

    const-string v0, "Unrecognized codec identifier."

    const/4 v3, 0x0

    invoke-static {v3, v0}, Lo/D;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lo/D;

    move-result-object v0

    throw v0

    .line 67
    :pswitch_1
    new-instance v0, Ljava/util/ArrayList;

    const/4 v5, 0x3

    invoke-direct {v0, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 68
    iget-object v5, v3, Ll0/c;->b:Ljava/lang/String;

    invoke-virtual {v3, v5}, Ll0/c;->a(Ljava/lang/String;)[B

    move-result-object v5

    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 69
    invoke-static/range {v22 .. v22}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v5

    sget-object v9, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {v5, v9}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    move-result-object v5

    move-object/from16 v35, v2

    iget-wide v1, v3, Ll0/c;->S:J

    invoke-virtual {v5, v1, v2}, Ljava/nio/ByteBuffer;->putLong(J)Ljava/nio/ByteBuffer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object v1

    .line 70
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 71
    invoke-static/range {v22 .. v22}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v1

    invoke-virtual {v1, v9}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    move-result-object v1

    move-object v2, v4

    iget-wide v4, v3, Ll0/c;->T:J

    invoke-virtual {v1, v4, v5}, Ljava/nio/ByteBuffer;->putLong(J)Ljava/nio/ByteBuffer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object v1

    .line 72
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 73
    const-string v12, "audio/opus"

    const/16 v1, 0x1680

    :goto_e
    move v4, v1

    const/4 v9, 0x0

    :goto_f
    move-object v1, v0

    const/4 v0, -0x1

    goto/16 :goto_24

    :pswitch_2
    move-object/from16 v35, v2

    move-object v2, v4

    .line 74
    invoke-virtual {v3, v5}, Ll0/c;->a(Ljava/lang/String;)[B

    move-result-object v0

    invoke-static {v0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    .line 75
    const-string v12, "audio/flac"

    :goto_10
    move-object v1, v0

    :goto_11
    const/4 v0, -0x1

    :goto_12
    const/4 v4, -0x1

    :goto_13
    const/4 v9, 0x0

    goto/16 :goto_24

    :pswitch_3
    move-object/from16 v35, v2

    move-object v2, v4

    .line 76
    const-string v12, "audio/eac3"

    :goto_14
    const/4 v0, -0x1

    :goto_15
    const/4 v1, 0x0

    goto :goto_12

    :pswitch_4
    move-object/from16 v35, v2

    move-object v2, v4

    .line 77
    const-string v12, "video/mpeg2"

    goto :goto_14

    :pswitch_5
    move-object/from16 v35, v2

    move-object v2, v4

    move-object v12, v6

    goto :goto_14

    :pswitch_6
    move-object/from16 v35, v2

    move-object v2, v4

    move-object v12, v14

    goto :goto_14

    :pswitch_7
    move-object/from16 v35, v2

    move-object v2, v4

    .line 78
    new-instance v0, Lr/o;

    iget-object v1, v3, Ll0/c;->b:Ljava/lang/String;

    invoke-virtual {v3, v1}, Ll0/c;->a(Ljava/lang/String;)[B

    move-result-object v1

    invoke-direct {v0, v1}, Lr/o;-><init>([B)V

    const/4 v1, 0x0

    const/4 v9, 0x0

    .line 79
    invoke-static {v0, v1, v9}, LT/x;->a(Lr/o;ZLL/T;)LT/x;

    move-result-object v0

    .line 80
    iget-object v1, v0, LT/x;->a:Ljava/util/List;

    .line 81
    iget v4, v0, LT/x;->b:I

    iput v4, v3, Ll0/c;->Z:I

    .line 82
    iget-object v0, v0, LT/x;->k:Ljava/lang/String;

    .line 83
    const-string v12, "video/hevc"

    :goto_16
    move-object v9, v0

    :goto_17
    const/4 v0, -0x1

    const/4 v4, -0x1

    goto/16 :goto_24

    :pswitch_8
    move-object/from16 v35, v2

    move-object v2, v4

    .line 84
    sget-object v0, Ll0/d;->f0:[B

    .line 85
    invoke-virtual {v3, v5}, Ll0/c;->a(Ljava/lang/String;)[B

    move-result-object v1

    invoke-static {v0, v1}, LS0/I;->o(Ljava/lang/Object;Ljava/lang/Object;)LS0/Z;

    move-result-object v0

    move-object v1, v0

    move-object v12, v13

    goto :goto_11

    :pswitch_9
    move-object/from16 v35, v2

    move-object v2, v4

    .line 86
    iget v1, v3, Ll0/c;->Q:I

    invoke-static {v1}, Lr/w;->y(I)I

    move-result v1

    if-nez v1, :cond_56

    .line 87
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v4, "Unsupported little endian PCM bit depth: "

    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v4, v3, Ll0/c;->Q:I

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v9, v0}, Lr/k;->w(Ljava/lang/String;Ljava/lang/String;)V

    :goto_18
    move-object/from16 v12, v34

    goto :goto_14

    :cond_56
    move v0, v1

    :goto_19
    move-object/from16 v12, v33

    goto :goto_15

    :pswitch_a
    move-object/from16 v35, v2

    move-object v2, v4

    .line 88
    iget v1, v3, Ll0/c;->Q:I

    move/from16 v4, v22

    if-ne v1, v4, :cond_57

    move-object/from16 v12, v33

    const/4 v0, 0x3

    goto :goto_15

    :cond_57
    const/16 v4, 0x10

    if-ne v1, v4, :cond_58

    const/high16 v0, 0x10000000

    goto :goto_19

    :cond_58
    const/16 v4, 0x18

    if-ne v1, v4, :cond_59

    const/high16 v0, 0x50000000

    goto :goto_19

    :cond_59
    const/16 v4, 0x20

    if-ne v1, v4, :cond_5a

    const/high16 v0, 0x60000000

    goto :goto_19

    .line 89
    :cond_5a
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v4, "Unsupported big endian PCM bit depth: "

    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v4, v3, Ll0/c;->Q:I

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v9, v0}, Lr/k;->w(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_18

    :pswitch_b
    move-object/from16 v35, v2

    move-object v2, v4

    .line 90
    iget v1, v3, Ll0/c;->Q:I

    const/16 v4, 0x20

    if-ne v1, v4, :cond_5b

    move-object/from16 v12, v33

    const/4 v0, 0x4

    goto/16 :goto_15

    .line 91
    :cond_5b
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v4, "Unsupported floating point PCM bit depth: "

    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v4, v3, Ll0/c;->Q:I

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v9, v0}, Lr/k;->w(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_18

    :pswitch_c
    move-object/from16 v35, v2

    move-object v2, v4

    goto/16 :goto_14

    :pswitch_d
    move-object/from16 v35, v2

    move-object v2, v4

    move-object v12, v11

    goto/16 :goto_14

    :pswitch_e
    move-object/from16 v35, v2

    move-object v2, v4

    .line 92
    const-string v12, "video/x-vnd.on2.vp9"

    goto/16 :goto_14

    :pswitch_f
    move-object/from16 v35, v2

    move-object v2, v4

    .line 93
    const-string v12, "video/x-vnd.on2.vp8"

    goto/16 :goto_14

    :pswitch_10
    move-object/from16 v35, v2

    move-object v2, v4

    .line 94
    const-string v12, "video/av01"

    goto/16 :goto_14

    :pswitch_11
    move-object/from16 v35, v2

    move-object v2, v4

    .line 95
    const-string v12, "audio/vnd.dts"

    goto/16 :goto_14

    :pswitch_12
    move-object/from16 v35, v2

    move-object v2, v4

    .line 96
    const-string v12, "audio/ac3"

    goto/16 :goto_14

    :pswitch_13
    move-object/from16 v35, v2

    move-object v2, v4

    .line 97
    invoke-virtual {v3, v5}, Ll0/c;->a(Ljava/lang/String;)[B

    move-result-object v0

    invoke-static {v0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    .line 98
    iget-object v1, v3, Ll0/c;->k:[B

    .line 99
    new-instance v4, LT/K;

    .line 100
    array-length v5, v1

    invoke-direct {v4, v1, v5}, LT/K;-><init>([BI)V

    const/4 v1, 0x0

    .line 101
    invoke-static {v4, v1}, LT/b;->p(LT/K;Z)LT/a;

    move-result-object v4

    .line 102
    iget v1, v4, LT/a;->b:I

    iput v1, v3, Ll0/c;->R:I

    .line 103
    iget v1, v4, LT/a;->c:I

    iput v1, v3, Ll0/c;->P:I

    .line 104
    iget-object v1, v4, LT/a;->a:Ljava/lang/String;

    .line 105
    const-string v12, "audio/mp4a-latm"

    move-object v9, v1

    const/4 v4, -0x1

    goto/16 :goto_f

    :pswitch_14
    move-object/from16 v35, v2

    move-object v2, v4

    .line 106
    const-string v12, "audio/vnd.dts.hd"

    goto/16 :goto_14

    :pswitch_15
    move-object/from16 v35, v2

    move-object v2, v4

    .line 107
    invoke-virtual {v3, v5}, Ll0/c;->a(Ljava/lang/String;)[B

    move-result-object v0

    invoke-static {v0}, LS0/I;->n(Ljava/lang/Object;)LS0/Z;

    move-result-object v0

    move-object v1, v0

    move-object v12, v10

    goto/16 :goto_11

    :pswitch_16
    move-object/from16 v35, v2

    move-object v2, v4

    .line 108
    new-instance v0, Lr/o;

    iget-object v1, v3, Ll0/c;->b:Ljava/lang/String;

    invoke-virtual {v3, v1}, Ll0/c;->a(Ljava/lang/String;)[B

    move-result-object v1

    invoke-direct {v0, v1}, Lr/o;-><init>([B)V

    invoke-static {v0}, LT/e;->a(Lr/o;)LT/e;

    move-result-object v0

    .line 109
    iget-object v1, v0, LT/e;->a:Ljava/util/ArrayList;

    .line 110
    iget v4, v0, LT/e;->b:I

    iput v4, v3, Ll0/c;->Z:I

    .line 111
    iget-object v0, v0, LT/e;->l:Ljava/lang/String;

    .line 112
    const-string v12, "video/avc"

    goto/16 :goto_16

    :pswitch_17
    move-object/from16 v35, v2

    move-object v2, v4

    const/4 v15, 0x4

    .line 113
    new-array v0, v15, [B

    .line 114
    invoke-virtual {v3, v5}, Ll0/c;->a(Ljava/lang/String;)[B

    move-result-object v1

    const/4 v4, 0x0

    invoke-static {v1, v4, v0, v4, v15}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 115
    invoke-static {v0}, LS0/I;->n(Ljava/lang/Object;)LS0/Z;

    move-result-object v0

    move-object v1, v0

    move-object v12, v8

    goto/16 :goto_11

    :pswitch_18
    move-object/from16 v35, v2

    move-object v2, v4

    .line 116
    new-instance v0, Lr/o;

    iget-object v1, v3, Ll0/c;->b:Ljava/lang/String;

    .line 117
    invoke-virtual {v3, v1}, Ll0/c;->a(Ljava/lang/String;)[B

    move-result-object v1

    invoke-direct {v0, v1}, Lr/o;-><init>([B)V

    const/16 v4, 0x10

    .line 118
    :try_start_0
    invoke-virtual {v0, v4}, Lr/o;->H(I)V

    .line 119
    invoke-virtual {v0}, Lr/o;->l()J

    move-result-wide v4

    const-wide/32 v18, 0x58564944

    cmp-long v1, v4, v18

    if-nez v1, :cond_5c

    .line 120
    new-instance v0, Landroid/util/Pair;

    const-string v1, "video/divx"
    :try_end_0
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    const/4 v9, 0x0

    :try_start_1
    invoke-direct {v0, v1, v9}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_1 .. :try_end_1} :catch_2

    :goto_1a
    const/4 v9, 0x0

    goto/16 :goto_1c

    :catch_0
    const/4 v9, 0x0

    goto/16 :goto_1d

    :cond_5c
    const-wide/32 v18, 0x33363248

    cmp-long v1, v4, v18

    if-nez v1, :cond_5d

    .line 121
    :try_start_2
    new-instance v0, Landroid/util/Pair;

    const-string v1, "video/3gpp"
    :try_end_2
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_2 .. :try_end_2} :catch_0

    const/4 v9, 0x0

    :try_start_3
    invoke-direct {v0, v1, v9}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_3
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_3 .. :try_end_3} :catch_2

    goto :goto_1a

    :cond_5d
    const-wide/32 v18, 0x31435657

    cmp-long v1, v4, v18

    if-nez v1, :cond_61

    .line 122
    :try_start_4
    iget v1, v0, Lr/o;->b:I

    add-int/lit8 v1, v1, 0x14

    .line 123
    iget-object v0, v0, Lr/o;->a:[B

    .line 124
    :goto_1b
    array-length v4, v0

    const/4 v15, 0x4

    sub-int/2addr v4, v15

    if-ge v1, v4, :cond_60

    .line 125
    aget-byte v4, v0, v1

    if-nez v4, :cond_5e

    add-int/lit8 v4, v1, 0x1

    aget-byte v4, v0, v4

    if-nez v4, :cond_5e

    add-int/lit8 v4, v1, 0x2

    aget-byte v4, v0, v4

    const/4 v5, 0x1

    if-ne v4, v5, :cond_5e

    add-int/lit8 v4, v1, 0x3

    aget-byte v4, v0, v4

    const/16 v5, 0xf

    if-ne v4, v5, :cond_5f

    .line 126
    array-length v4, v0

    invoke-static {v0, v1, v4}, Ljava/util/Arrays;->copyOfRange([BII)[B

    move-result-object v0

    .line 127
    new-instance v1, Landroid/util/Pair;

    const-string v4, "video/wvc1"

    invoke-static {v0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-direct {v1, v4, v0}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    move-object v0, v1

    goto :goto_1a

    :cond_5e
    const/16 v5, 0xf

    :cond_5f
    add-int/lit8 v1, v1, 0x1

    goto :goto_1b

    .line 128
    :cond_60
    const-string v0, "Failed to find FourCC VC1 initialization data"
    :try_end_4
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_4 .. :try_end_4} :catch_0

    const/4 v3, 0x0

    :try_start_5
    invoke-static {v3, v0}, Lo/D;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lo/D;

    move-result-object v0
    :try_end_5
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_5 .. :try_end_5} :catch_1

    :try_start_6
    throw v0
    :try_end_6
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_6 .. :try_end_6} :catch_0

    :catch_1
    move-object v9, v3

    goto :goto_1d

    .line 129
    :cond_61
    const-string v0, "Unknown FourCC. Setting mimeType to video/x-unknown"

    invoke-static {v9, v0}, Lr/k;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 130
    new-instance v0, Landroid/util/Pair;

    const/4 v9, 0x0

    invoke-direct {v0, v12, v9}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 131
    :goto_1c
    iget-object v1, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    move-object v12, v1

    check-cast v12, Ljava/lang/String;

    .line 132
    iget-object v0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    move-object/from16 v25, v0

    check-cast v25, Ljava/util/List;

    move-object/from16 v1, v25

    goto/16 :goto_17

    .line 133
    :catch_2
    :goto_1d
    const-string v0, "Error parsing FourCC private data"

    invoke-static {v9, v0}, Lo/D;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lo/D;

    move-result-object v0

    throw v0

    :pswitch_19
    move-object/from16 v35, v2

    move-object v2, v4

    .line 134
    const-string v12, "audio/mpeg"

    :goto_1e
    const/4 v0, -0x1

    const/4 v1, 0x0

    const/16 v4, 0x1000

    goto/16 :goto_13

    :pswitch_1a
    move-object/from16 v35, v2

    move-object v2, v4

    .line 135
    const-string v12, "audio/mpeg-L2"

    goto :goto_1e

    :pswitch_1b
    move-object/from16 v35, v2

    move-object v2, v4

    .line 136
    invoke-virtual {v3, v5}, Ll0/c;->a(Ljava/lang/String;)[B

    move-result-object v0

    .line 137
    const-string v1, "Error parsing vorbis codec private"

    const/16 v23, 0x0

    :try_start_7
    aget-byte v4, v0, v23

    const/4 v5, 0x2

    if-ne v4, v5, :cond_67

    const/4 v4, 0x0

    const/4 v5, 0x1

    .line 138
    :goto_1f
    aget-byte v9, v0, v5

    const/16 v12, 0xff

    and-int/2addr v9, v12

    if-ne v9, v12, :cond_62

    add-int/lit16 v4, v4, 0xff

    add-int/lit8 v5, v5, 0x1

    goto :goto_1f

    :cond_62
    add-int/lit8 v5, v5, 0x1

    add-int/2addr v4, v9

    const/4 v9, 0x0

    .line 139
    :goto_20
    aget-byte v15, v0, v5

    and-int/2addr v15, v12

    if-ne v15, v12, :cond_63

    add-int/lit16 v9, v9, 0xff

    add-int/lit8 v5, v5, 0x1

    goto :goto_20

    :cond_63
    add-int/lit8 v5, v5, 0x1

    add-int/2addr v9, v15

    .line 140
    aget-byte v12, v0, v5

    const/4 v15, 0x1

    if-ne v12, v15, :cond_66

    .line 141
    new-array v12, v4, [B

    const/4 v15, 0x0

    .line 142
    invoke-static {v0, v5, v12, v15, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    add-int/2addr v5, v4

    .line 143
    aget-byte v4, v0, v5

    const/4 v15, 0x3

    if-ne v4, v15, :cond_65

    add-int/2addr v5, v9

    .line 144
    aget-byte v4, v0, v5

    const/4 v9, 0x5

    if-ne v4, v9, :cond_64

    .line 145
    array-length v4, v0

    sub-int/2addr v4, v5

    new-array v4, v4, [B

    .line 146
    array-length v9, v0

    sub-int/2addr v9, v5

    const/4 v15, 0x0

    invoke-static {v0, v5, v4, v15, v9}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 147
    new-instance v0, Ljava/util/ArrayList;

    const/4 v5, 0x2

    invoke-direct {v0, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 148
    invoke-virtual {v0, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 149
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_7
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_7 .. :try_end_7} :catch_3

    .line 150
    const-string v12, "audio/vorbis"

    const/16 v1, 0x2000

    goto/16 :goto_e

    :catch_3
    const/4 v3, 0x0

    goto :goto_21

    :cond_64
    const/4 v3, 0x0

    .line 151
    :try_start_8
    invoke-static {v3, v1}, Lo/D;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lo/D;

    move-result-object v0

    throw v0

    :cond_65
    const/4 v3, 0x0

    .line 152
    invoke-static {v3, v1}, Lo/D;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lo/D;

    move-result-object v0

    throw v0

    :cond_66
    const/4 v3, 0x0

    .line 153
    invoke-static {v3, v1}, Lo/D;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lo/D;

    move-result-object v0

    throw v0

    :cond_67
    const/4 v3, 0x0

    .line 154
    invoke-static {v3, v1}, Lo/D;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lo/D;

    move-result-object v0

    throw v0
    :try_end_8
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_8 .. :try_end_8} :catch_4

    .line 155
    :catch_4
    :goto_21
    invoke-static {v3, v1}, Lo/D;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lo/D;

    move-result-object v0

    throw v0

    :pswitch_1c
    move-object/from16 v35, v2

    move-object v2, v4

    .line 156
    new-instance v0, LT/J;

    invoke-direct {v0}, LT/J;-><init>()V

    iput-object v0, v3, Ll0/c;->U:LT/J;

    .line 157
    const-string v12, "audio/true-hd"

    goto/16 :goto_14

    :pswitch_1d
    move-object/from16 v35, v2

    move-object v2, v4

    .line 158
    new-instance v1, Lr/o;

    iget-object v4, v3, Ll0/c;->b:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ll0/c;->a(Ljava/lang/String;)[B

    move-result-object v4

    invoke-direct {v1, v4}, Lr/o;-><init>([B)V

    .line 159
    :try_start_9
    invoke-virtual {v1}, Lr/o;->n()I

    move-result v4

    const/4 v15, 0x1

    if-ne v4, v15, :cond_68

    goto :goto_22

    :cond_68
    const v5, 0xfffe

    if-ne v4, v5, :cond_69

    const/16 v4, 0x18

    .line 160
    invoke-virtual {v1, v4}, Lr/o;->G(I)V

    .line 161
    invoke-virtual {v1}, Lr/o;->o()J

    move-result-wide v4

    .line 162
    sget-object v12, Ll0/d;->i0:Ljava/util/UUID;

    .line 163
    invoke-virtual {v12}, Ljava/util/UUID;->getMostSignificantBits()J

    move-result-wide v17

    cmp-long v4, v4, v17

    if-nez v4, :cond_69

    .line 164
    invoke-virtual {v1}, Lr/o;->o()J

    move-result-wide v4

    invoke-virtual {v12}, Ljava/util/UUID;->getLeastSignificantBits()J

    move-result-wide v17
    :try_end_9
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_9 .. :try_end_9} :catch_5

    cmp-long v1, v4, v17

    if-nez v1, :cond_69

    .line 165
    :goto_22
    iget v1, v3, Ll0/c;->Q:I

    invoke-static {v1}, Lr/w;->y(I)I

    move-result v1

    if-nez v1, :cond_56

    .line 166
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v4, "Unsupported PCM bit depth: "

    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v4, v3, Ll0/c;->Q:I

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v9, v0}, Lr/k;->w(Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_18

    .line 167
    :cond_69
    const-string v0, "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown"

    invoke-static {v9, v0}, Lr/k;->w(Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_18

    .line 168
    :catch_5
    const-string v0, "Error parsing MS/ACM codec private"

    const/4 v3, 0x0

    invoke-static {v3, v0}, Lo/D;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lo/D;

    move-result-object v0

    throw v0

    :pswitch_1e
    move-object/from16 v35, v2

    move-object v2, v4

    .line 169
    iget-object v0, v3, Ll0/c;->k:[B

    if-nez v0, :cond_6a

    const/4 v0, 0x0

    goto :goto_23

    :cond_6a
    invoke-static {v0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    .line 170
    :goto_23
    const-string v12, "video/mp4v-es"

    goto/16 :goto_10

    .line 171
    :goto_24
    iget-object v5, v3, Ll0/c;->O:[B

    if-eqz v5, :cond_6b

    .line 172
    new-instance v5, Lr/o;

    iget-object v15, v3, Ll0/c;->O:[B

    invoke-direct {v5, v15}, Lr/o;-><init>([B)V

    .line 173
    invoke-static {v5}, LP1/x;->c(Lr/o;)LP1/x;

    move-result-object v5

    if-eqz v5, :cond_6b

    .line 174
    iget-object v9, v5, LP1/x;->b:Ljava/lang/String;

    .line 175
    const-string v12, "video/dolby-vision"

    .line 176
    :cond_6b
    iget-boolean v5, v3, Ll0/c;->W:Z

    .line 177
    iget-boolean v15, v3, Ll0/c;->V:Z

    if-eqz v15, :cond_6c

    const/4 v15, 0x2

    goto :goto_25

    :cond_6c
    const/4 v15, 0x0

    :goto_25
    or-int/2addr v5, v15

    .line 178
    new-instance v15, Lo/m;

    invoke-direct {v15}, Lo/m;-><init>()V

    .line 179
    invoke-static {v12}, Lo/C;->i(Ljava/lang/String;)Z

    move-result v17

    move-object/from16 v28, v2

    sget-object v2, Ll0/d;->j0:Ljava/util/Map;

    if-eqz v17, :cond_6d

    .line 180
    iget v6, v3, Ll0/c;->P:I

    .line 181
    iput v6, v15, Lo/m;->B:I

    .line 182
    iget v6, v3, Ll0/c;->R:I

    .line 183
    iput v6, v15, Lo/m;->C:I

    .line 184
    iput v0, v15, Lo/m;->D:I

    const/4 v11, 0x1

    goto/16 :goto_2f

    .line 185
    :cond_6d
    invoke-static {v12}, Lo/C;->l(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_7b

    .line 186
    iget v0, v3, Ll0/c;->r:I

    if-nez v0, :cond_70

    .line 187
    iget v0, v3, Ll0/c;->p:I

    const/4 v6, -0x1

    if-ne v0, v6, :cond_6e

    iget v0, v3, Ll0/c;->m:I

    :cond_6e
    iput v0, v3, Ll0/c;->p:I

    .line 188
    iget v0, v3, Ll0/c;->q:I

    if-ne v0, v6, :cond_6f

    iget v0, v3, Ll0/c;->n:I

    :cond_6f
    iput v0, v3, Ll0/c;->q:I

    goto :goto_26

    :cond_70
    const/4 v6, -0x1

    .line 189
    :goto_26
    iget v0, v3, Ll0/c;->p:I

    if-eq v0, v6, :cond_71

    iget v8, v3, Ll0/c;->q:I

    if-eq v8, v6, :cond_71

    .line 190
    iget v6, v3, Ll0/c;->n:I

    mul-int/2addr v6, v0

    int-to-float v0, v6

    iget v6, v3, Ll0/c;->m:I

    mul-int/2addr v6, v8

    int-to-float v6, v6

    div-float/2addr v0, v6

    goto :goto_27

    :cond_71
    move/from16 v0, v24

    .line 191
    :goto_27
    iget-boolean v6, v3, Ll0/c;->y:Z

    if-eqz v6, :cond_74

    .line 192
    iget v6, v3, Ll0/c;->E:F

    cmpl-float v6, v6, v24

    if-eqz v6, :cond_73

    iget v6, v3, Ll0/c;->F:F

    cmpl-float v6, v6, v24

    if-eqz v6, :cond_73

    iget v6, v3, Ll0/c;->G:F

    cmpl-float v6, v6, v24

    if-eqz v6, :cond_73

    iget v6, v3, Ll0/c;->H:F

    cmpl-float v6, v6, v24

    if-eqz v6, :cond_73

    iget v6, v3, Ll0/c;->I:F

    cmpl-float v6, v6, v24

    if-eqz v6, :cond_73

    iget v6, v3, Ll0/c;->J:F

    cmpl-float v6, v6, v24

    if-eqz v6, :cond_73

    iget v6, v3, Ll0/c;->K:F

    cmpl-float v6, v6, v24

    if-eqz v6, :cond_73

    iget v6, v3, Ll0/c;->L:F

    cmpl-float v6, v6, v24

    if-eqz v6, :cond_73

    iget v6, v3, Ll0/c;->M:F

    cmpl-float v6, v6, v24

    if-eqz v6, :cond_73

    iget v6, v3, Ll0/c;->N:F

    cmpl-float v6, v6, v24

    if-nez v6, :cond_72

    goto/16 :goto_28

    :cond_72
    const/16 v6, 0x19

    .line 193
    new-array v6, v6, [B

    .line 194
    invoke-static {v6}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    move-result-object v8

    sget-object v10, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {v8, v10}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    move-result-object v8

    const/4 v10, 0x0

    .line 195
    invoke-virtual {v8, v10}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 196
    iget v10, v3, Ll0/c;->E:F

    const v11, 0x47435000    # 50000.0f

    mul-float/2addr v10, v11

    const/high16 v13, 0x3f000000    # 0.5f

    add-float/2addr v10, v13

    float-to-int v10, v10

    int-to-short v10, v10

    invoke-virtual {v8, v10}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 197
    iget v10, v3, Ll0/c;->F:F

    mul-float/2addr v10, v11

    add-float/2addr v10, v13

    float-to-int v10, v10

    int-to-short v10, v10

    invoke-virtual {v8, v10}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 198
    iget v10, v3, Ll0/c;->G:F

    mul-float/2addr v10, v11

    add-float/2addr v10, v13

    float-to-int v10, v10

    int-to-short v10, v10

    invoke-virtual {v8, v10}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 199
    iget v10, v3, Ll0/c;->H:F

    mul-float/2addr v10, v11

    add-float/2addr v10, v13

    float-to-int v10, v10

    int-to-short v10, v10

    invoke-virtual {v8, v10}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 200
    iget v10, v3, Ll0/c;->I:F

    mul-float/2addr v10, v11

    add-float/2addr v10, v13

    float-to-int v10, v10

    int-to-short v10, v10

    invoke-virtual {v8, v10}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 201
    iget v10, v3, Ll0/c;->J:F

    mul-float/2addr v10, v11

    add-float/2addr v10, v13

    float-to-int v10, v10

    int-to-short v10, v10

    invoke-virtual {v8, v10}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 202
    iget v10, v3, Ll0/c;->K:F

    mul-float/2addr v10, v11

    add-float/2addr v10, v13

    float-to-int v10, v10

    int-to-short v10, v10

    invoke-virtual {v8, v10}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 203
    iget v10, v3, Ll0/c;->L:F

    mul-float/2addr v10, v11

    add-float/2addr v10, v13

    float-to-int v10, v10

    int-to-short v10, v10

    invoke-virtual {v8, v10}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 204
    iget v10, v3, Ll0/c;->M:F

    add-float/2addr v10, v13

    float-to-int v10, v10

    int-to-short v10, v10

    invoke-virtual {v8, v10}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 205
    iget v10, v3, Ll0/c;->N:F

    add-float/2addr v10, v13

    float-to-int v10, v10

    int-to-short v10, v10

    invoke-virtual {v8, v10}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 206
    iget v10, v3, Ll0/c;->C:I

    int-to-short v10, v10

    invoke-virtual {v8, v10}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 207
    iget v10, v3, Ll0/c;->D:I

    int-to-short v10, v10

    invoke-virtual {v8, v10}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    move-object/from16 v42, v6

    goto :goto_29

    :cond_73
    :goto_28
    const/16 v42, 0x0

    .line 208
    :goto_29
    iget v6, v3, Ll0/c;->z:I

    .line 209
    iget v8, v3, Ll0/c;->B:I

    .line 210
    iget v10, v3, Ll0/c;->A:I

    .line 211
    iget v11, v3, Ll0/c;->o:I

    .line 212
    new-instance v36, Lo/f;

    move/from16 v41, v11

    move/from16 v37, v6

    move/from16 v38, v8

    move/from16 v39, v10

    move/from16 v40, v11

    invoke-direct/range {v36 .. v42}, Lo/f;-><init>(IIIII[B)V

    move-object/from16 v6, v36

    goto :goto_2a

    :cond_74
    const/4 v6, 0x0

    .line 213
    :goto_2a
    iget-object v8, v3, Ll0/c;->a:Ljava/lang/String;

    if-eqz v8, :cond_75

    invoke-interface {v2, v8}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_75

    .line 214
    iget-object v8, v3, Ll0/c;->a:Ljava/lang/String;

    invoke-interface {v2, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Integer;

    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v8

    move/from16 v26, v8

    goto :goto_2b

    :cond_75
    const/16 v26, -0x1

    .line 215
    :goto_2b
    iget v8, v3, Ll0/c;->s:I

    if-nez v8, :cond_7a

    iget v8, v3, Ll0/c;->t:F

    const/4 v10, 0x0

    .line 216
    invoke-static {v8, v10}, Ljava/lang/Float;->compare(FF)I

    move-result v8

    if-nez v8, :cond_7a

    iget v8, v3, Ll0/c;->u:F

    .line 217
    invoke-static {v8, v10}, Ljava/lang/Float;->compare(FF)I

    move-result v8

    if-nez v8, :cond_7a

    .line 218
    iget v8, v3, Ll0/c;->v:F

    invoke-static {v8, v10}, Ljava/lang/Float;->compare(FF)I

    move-result v8

    if-nez v8, :cond_76

    const/4 v8, 0x0

    goto :goto_2d

    .line 219
    :cond_76
    iget v8, v3, Ll0/c;->v:F

    const/high16 v10, 0x42b40000    # 90.0f

    invoke-static {v8, v10}, Ljava/lang/Float;->compare(FF)I

    move-result v8

    if-nez v8, :cond_77

    const/16 v8, 0x5a

    goto :goto_2d

    .line 220
    :cond_77
    iget v8, v3, Ll0/c;->v:F

    const/high16 v10, -0x3ccc0000    # -180.0f

    invoke-static {v8, v10}, Ljava/lang/Float;->compare(FF)I

    move-result v8

    if-eqz v8, :cond_79

    iget v8, v3, Ll0/c;->v:F

    const/high16 v10, 0x43340000    # 180.0f

    .line 221
    invoke-static {v8, v10}, Ljava/lang/Float;->compare(FF)I

    move-result v8

    if-nez v8, :cond_78

    goto :goto_2c

    .line 222
    :cond_78
    iget v8, v3, Ll0/c;->v:F

    const/high16 v10, -0x3d4c0000    # -90.0f

    invoke-static {v8, v10}, Ljava/lang/Float;->compare(FF)I

    move-result v8

    if-nez v8, :cond_7a

    const/16 v8, 0x10e

    goto :goto_2d

    :cond_79
    :goto_2c
    const/16 v8, 0xb4

    goto :goto_2d

    :cond_7a
    move/from16 v8, v26

    .line 223
    :goto_2d
    iget v10, v3, Ll0/c;->m:I

    .line 224
    iput v10, v15, Lo/m;->t:I

    .line 225
    iget v10, v3, Ll0/c;->n:I

    .line 226
    iput v10, v15, Lo/m;->u:I

    .line 227
    iput v0, v15, Lo/m;->x:F

    .line 228
    iput v8, v15, Lo/m;->w:I

    .line 229
    iget-object v0, v3, Ll0/c;->w:[B

    .line 230
    iput-object v0, v15, Lo/m;->y:[B

    .line 231
    iget v0, v3, Ll0/c;->x:I

    .line 232
    iput v0, v15, Lo/m;->z:I

    .line 233
    iput-object v6, v15, Lo/m;->A:Lo/f;

    const/4 v11, 0x2

    goto :goto_2f

    .line 234
    :cond_7b
    invoke-virtual {v6, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_7d

    .line 235
    invoke-virtual {v13, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_7d

    .line 236
    invoke-virtual {v14, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_7d

    .line 237
    invoke-virtual {v10, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_7d

    .line 238
    invoke-virtual {v11, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_7d

    .line 239
    invoke-virtual {v8, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_7c

    goto :goto_2e

    .line 240
    :cond_7c
    const-string v0, "Unexpected MIME type."

    const/4 v3, 0x0

    invoke-static {v3, v0}, Lo/D;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lo/D;

    move-result-object v0

    throw v0

    :cond_7d
    :goto_2e
    const/4 v11, 0x3

    .line 241
    :goto_2f
    iget-object v0, v3, Ll0/c;->a:Ljava/lang/String;

    if-eqz v0, :cond_7e

    invoke-interface {v2, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_7e

    .line 242
    iget-object v0, v3, Ll0/c;->a:Ljava/lang/String;

    .line 243
    iput-object v0, v15, Lo/m;->b:Ljava/lang/String;

    .line 244
    :cond_7e
    invoke-static/range {v32 .. v32}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v0

    iput-object v0, v15, Lo/m;->a:Ljava/lang/String;

    .line 245
    invoke-static {v12}, Lo/C;->m(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, v15, Lo/m;->m:Ljava/lang/String;

    .line 246
    iput v4, v15, Lo/m;->n:I

    .line 247
    iget-object v0, v3, Ll0/c;->X:Ljava/lang/String;

    .line 248
    iput-object v0, v15, Lo/m;->d:Ljava/lang/String;

    .line 249
    iput v5, v15, Lo/m;->e:I

    .line 250
    iput-object v1, v15, Lo/m;->p:Ljava/util/List;

    .line 251
    iput-object v9, v15, Lo/m;->j:Ljava/lang/String;

    .line 252
    iget-object v0, v3, Ll0/c;->l:Lo/k;

    .line 253
    iput-object v0, v15, Lo/m;->q:Lo/k;

    .line 254
    new-instance v0, Lo/n;

    invoke-direct {v0, v15}, Lo/n;-><init>(Lo/m;)V

    .line 255
    iget v1, v3, Ll0/c;->c:I

    move-object/from16 v2, v35

    invoke-interface {v2, v1, v11}, LT/q;->E(II)LT/I;

    move-result-object v1

    iput-object v1, v3, Ll0/c;->Y:LT/I;

    .line 256
    invoke-interface {v1, v0}, LT/I;->a(Lo/n;)V

    .line 257
    iget v0, v3, Ll0/c;->c:I

    invoke-virtual {v7, v0, v3}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    move-object/from16 v2, v28

    goto/16 :goto_b

    .line 258
    :goto_30
    iput-object v3, v2, Ll0/d;->w:Ll0/c;

    goto/16 :goto_8

    :cond_7f
    const/4 v3, 0x0

    .line 259
    const-string v0, "CodecId is missing in TrackEntry element"

    invoke-static {v3, v0}, Lo/D;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lo/D;

    move-result-object v0

    throw v0

    :cond_80
    move-object v2, v4

    .line 260
    iget v0, v2, Ll0/d;->I:I

    const/4 v5, 0x2

    if-eq v0, v5, :cond_81

    :goto_31
    goto/16 :goto_8

    .line 261
    :cond_81
    iget v0, v2, Ll0/d;->O:I

    invoke-virtual {v7, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll0/c;

    .line 262
    iget-object v1, v0, Ll0/c;->Y:LT/I;

    .line 263
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 264
    iget-wide v3, v2, Ll0/d;->T:J

    cmp-long v1, v3, v17

    if-lez v1, :cond_82

    iget-object v1, v0, Ll0/c;->b:Ljava/lang/String;

    invoke-virtual {v8, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_82

    .line 265
    iget-object v1, v2, Ll0/d;->p:Lr/o;

    const/16 v22, 0x8

    .line 266
    invoke-static/range {v22 .. v22}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v3

    sget-object v4, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 267
    invoke-virtual {v3, v4}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    move-result-object v3

    iget-wide v4, v2, Ll0/d;->T:J

    .line 268
    invoke-virtual {v3, v4, v5}, Ljava/nio/ByteBuffer;->putLong(J)Ljava/nio/ByteBuffer;

    move-result-object v3

    .line 269
    invoke-virtual {v3}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object v3

    .line 270
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 271
    array-length v4, v3

    invoke-virtual {v1, v3, v4}, Lr/o;->E([BI)V

    :cond_82
    const/4 v1, 0x0

    const/4 v3, 0x0

    .line 272
    :goto_32
    iget v4, v2, Ll0/d;->M:I

    if-ge v1, v4, :cond_83

    .line 273
    iget-object v4, v2, Ll0/d;->N:[I

    aget v4, v4, v1

    add-int/2addr v3, v4

    add-int/lit8 v1, v1, 0x1

    goto :goto_32

    :cond_83
    const/4 v1, 0x0

    .line 274
    :goto_33
    iget v4, v2, Ll0/d;->M:I

    if-ge v1, v4, :cond_85

    .line 275
    iget-wide v4, v2, Ll0/d;->J:J

    iget v6, v0, Ll0/c;->e:I

    mul-int/2addr v6, v1

    const/16 v7, 0x3e8

    div-int/2addr v6, v7

    int-to-long v6, v6

    add-long v30, v4, v6

    .line 276
    iget v4, v2, Ll0/d;->Q:I

    if-nez v1, :cond_84

    .line 277
    iget-boolean v5, v2, Ll0/d;->S:Z

    if-nez v5, :cond_84

    or-int/lit8 v4, v4, 0x1

    :cond_84
    move/from16 v32, v4

    .line 278
    iget-object v4, v2, Ll0/d;->N:[I

    aget v33, v4, v1

    sub-int v34, v3, v33

    move-object/from16 v29, v0

    move-object/from16 v28, v2

    .line 279
    invoke-virtual/range {v28 .. v34}, Ll0/d;->f(Ll0/c;JIII)V

    add-int/lit8 v1, v1, 0x1

    move/from16 v3, v34

    goto :goto_33

    :cond_85
    const/4 v1, 0x0

    .line 280
    iput v1, v2, Ll0/d;->I:I

    :goto_34
    move-object/from16 v0, p1

    move v15, v1

    :goto_35
    const/4 v5, 0x1

    goto/16 :goto_4b

    :cond_86
    const/4 v1, 0x0

    .line 281
    iget v0, v7, Ll0/b;->e:I

    const v2, 0x1f43b675

    if-nez v0, :cond_8d

    move-object/from16 v0, p1

    const/4 v4, 0x4

    const/4 v5, 0x1

    .line 282
    invoke-virtual {v8, v0, v5, v1, v4}, Ll0/e;->b(LT/p;ZZI)J

    move-result-wide v28

    const-wide/16 v5, -0x2

    cmp-long v5, v28, v5

    if-nez v5, :cond_8b

    .line 283
    iget-object v5, v7, Ll0/b;->a:[B

    invoke-interface {v0}, LT/p;->o()V

    .line 284
    :goto_36
    invoke-interface {v0, v5, v1, v4}, LT/p;->B([BII)V

    .line 285
    aget-byte v4, v5, v1

    const/4 v1, 0x0

    :goto_37
    const/16 v6, 0x8

    if-ge v1, v6, :cond_88

    .line 286
    sget-object v6, Ll0/e;->d:[J

    aget-wide v28, v6, v1

    int-to-long v13, v4

    and-long v13, v28, v13

    cmp-long v13, v13, v17

    if-eqz v13, :cond_87

    add-int/lit8 v1, v1, 0x1

    :goto_38
    const/4 v4, -0x1

    goto :goto_39

    :cond_87
    add-int/lit8 v1, v1, 0x1

    const/16 v13, 0xae

    const/16 v14, 0xa0

    goto :goto_37

    :cond_88
    const/4 v1, -0x1

    goto :goto_38

    :goto_39
    if-eq v1, v4, :cond_89

    const/4 v4, 0x4

    if-gt v1, v4, :cond_89

    const/4 v4, 0x0

    .line 287
    invoke-static {v1, v4, v5}, Ll0/e;->a(IZ[B)J

    move-result-wide v13

    long-to-int v4, v13

    .line 288
    iget-object v13, v7, Ll0/b;->d:Le1/b;

    .line 289
    iget-object v13, v13, Le1/b;->k:Ljava/lang/Object;

    if-eq v4, v15, :cond_8a

    if-eq v4, v2, :cond_8a

    if-eq v4, v3, :cond_8a

    if-ne v4, v11, :cond_89

    goto :goto_3a

    :cond_89
    const/4 v1, 0x1

    goto :goto_3c

    .line 290
    :cond_8a
    :goto_3a
    invoke-interface {v0, v1}, LT/p;->q(I)V

    int-to-long v4, v4

    :goto_3b
    const/4 v1, 0x1

    goto :goto_3d

    .line 291
    :goto_3c
    invoke-interface {v0, v1}, LT/p;->q(I)V

    const/4 v1, 0x0

    const/4 v4, 0x4

    const/16 v13, 0xae

    const/16 v14, 0xa0

    goto :goto_36

    :cond_8b
    move-wide/from16 v4, v28

    goto :goto_3b

    :goto_3d
    cmp-long v11, v4, v20

    if-nez v11, :cond_8c

    const/4 v5, 0x0

    const/4 v15, 0x0

    goto/16 :goto_4b

    :cond_8c
    long-to-int v4, v4

    .line 292
    iput v4, v7, Ll0/b;->f:I

    .line 293
    iput v1, v7, Ll0/b;->e:I

    goto :goto_3e

    :cond_8d
    move-object/from16 v0, p1

    const/4 v1, 0x1

    .line 294
    :goto_3e
    iget v4, v7, Ll0/b;->e:I

    if-ne v4, v1, :cond_8e

    const/16 v4, 0x8

    const/4 v15, 0x0

    .line 295
    invoke-virtual {v8, v0, v15, v1, v4}, Ll0/e;->b(LT/p;ZZI)J

    move-result-wide v4

    iput-wide v4, v7, Ll0/b;->g:J

    const/4 v5, 0x2

    .line 296
    iput v5, v7, Ll0/b;->e:I

    .line 297
    :cond_8e
    iget-object v1, v7, Ll0/b;->d:Le1/b;

    iget v4, v7, Ll0/b;->f:I

    .line 298
    iget-object v5, v1, Le1/b;->k:Ljava/lang/Object;

    sparse-switch v4, :sswitch_data_2

    const/4 v5, 0x0

    goto :goto_3f

    :sswitch_42
    const/4 v5, 0x5

    goto :goto_3f

    :sswitch_43
    const/4 v5, 0x4

    goto :goto_3f

    :sswitch_44
    const/4 v5, 0x1

    goto :goto_3f

    :sswitch_45
    const/4 v5, 0x3

    goto :goto_3f

    :sswitch_46
    const/4 v5, 0x2

    :goto_3f
    if-eqz v5, :cond_b3

    const/4 v15, 0x1

    if-eq v5, v15, :cond_a2

    const-wide/16 v2, 0x8

    const/4 v6, 0x2

    if-eq v5, v6, :cond_a0

    const/4 v15, 0x3

    if-eq v5, v15, :cond_96

    const/4 v15, 0x4

    if-eq v5, v15, :cond_95

    const/4 v9, 0x5

    if-ne v5, v9, :cond_94

    .line 299
    iget-wide v5, v7, Ll0/b;->g:J

    const-wide/16 v8, 0x4

    cmp-long v8, v5, v8

    if-eqz v8, :cond_90

    cmp-long v2, v5, v2

    if-nez v2, :cond_8f

    goto :goto_40

    .line 300
    :cond_8f
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Invalid float size: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-wide v1, v7, Ll0/b;->g:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v3, 0x0

    invoke-static {v3, v0}, Lo/D;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lo/D;

    move-result-object v0

    throw v0

    :cond_90
    :goto_40
    long-to-int v2, v5

    .line 301
    invoke-virtual {v7, v0, v2}, Ll0/b;->a(LT/p;I)J

    move-result-wide v5

    const/4 v15, 0x4

    if-ne v2, v15, :cond_91

    long-to-int v2, v5

    .line 302
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    float-to-double v2, v2

    goto :goto_41

    .line 303
    :cond_91
    invoke-static {v5, v6}, Ljava/lang/Double;->longBitsToDouble(J)D

    move-result-wide v2

    .line 304
    :goto_41
    iget-object v1, v1, Le1/b;->k:Ljava/lang/Object;

    check-cast v1, Ll0/d;

    const/16 v5, 0xb5

    if-eq v4, v5, :cond_93

    const/16 v5, 0x4489

    if-eq v4, v5, :cond_92

    packed-switch v4, :pswitch_data_2

    packed-switch v4, :pswitch_data_3

    :goto_42
    const/4 v15, 0x0

    goto/16 :goto_43

    .line 305
    :pswitch_1f
    invoke-virtual {v1, v4}, Ll0/d;->d(I)V

    .line 306
    iget-object v1, v1, Ll0/d;->w:Ll0/c;

    double-to-float v2, v2

    .line 307
    iput v2, v1, Ll0/c;->v:F

    goto :goto_42

    .line 308
    :pswitch_20
    invoke-virtual {v1, v4}, Ll0/d;->d(I)V

    .line 309
    iget-object v1, v1, Ll0/d;->w:Ll0/c;

    double-to-float v2, v2

    .line 310
    iput v2, v1, Ll0/c;->u:F

    goto :goto_42

    .line 311
    :pswitch_21
    invoke-virtual {v1, v4}, Ll0/d;->d(I)V

    .line 312
    iget-object v1, v1, Ll0/d;->w:Ll0/c;

    double-to-float v2, v2

    .line 313
    iput v2, v1, Ll0/c;->t:F

    goto :goto_42

    .line 314
    :pswitch_22
    invoke-virtual {v1, v4}, Ll0/d;->d(I)V

    .line 315
    iget-object v1, v1, Ll0/d;->w:Ll0/c;

    double-to-float v2, v2

    .line 316
    iput v2, v1, Ll0/c;->N:F

    goto :goto_42

    .line 317
    :pswitch_23
    invoke-virtual {v1, v4}, Ll0/d;->d(I)V

    .line 318
    iget-object v1, v1, Ll0/d;->w:Ll0/c;

    double-to-float v2, v2

    .line 319
    iput v2, v1, Ll0/c;->M:F

    goto :goto_42

    .line 320
    :pswitch_24
    invoke-virtual {v1, v4}, Ll0/d;->d(I)V

    .line 321
    iget-object v1, v1, Ll0/d;->w:Ll0/c;

    double-to-float v2, v2

    .line 322
    iput v2, v1, Ll0/c;->L:F

    goto :goto_42

    .line 323
    :pswitch_25
    invoke-virtual {v1, v4}, Ll0/d;->d(I)V

    .line 324
    iget-object v1, v1, Ll0/d;->w:Ll0/c;

    double-to-float v2, v2

    .line 325
    iput v2, v1, Ll0/c;->K:F

    goto :goto_42

    .line 326
    :pswitch_26
    invoke-virtual {v1, v4}, Ll0/d;->d(I)V

    .line 327
    iget-object v1, v1, Ll0/d;->w:Ll0/c;

    double-to-float v2, v2

    .line 328
    iput v2, v1, Ll0/c;->J:F

    goto :goto_42

    .line 329
    :pswitch_27
    invoke-virtual {v1, v4}, Ll0/d;->d(I)V

    .line 330
    iget-object v1, v1, Ll0/d;->w:Ll0/c;

    double-to-float v2, v2

    .line 331
    iput v2, v1, Ll0/c;->I:F

    goto :goto_42

    .line 332
    :pswitch_28
    invoke-virtual {v1, v4}, Ll0/d;->d(I)V

    .line 333
    iget-object v1, v1, Ll0/d;->w:Ll0/c;

    double-to-float v2, v2

    .line 334
    iput v2, v1, Ll0/c;->H:F

    goto :goto_42

    .line 335
    :pswitch_29
    invoke-virtual {v1, v4}, Ll0/d;->d(I)V

    .line 336
    iget-object v1, v1, Ll0/d;->w:Ll0/c;

    double-to-float v2, v2

    .line 337
    iput v2, v1, Ll0/c;->G:F

    goto :goto_42

    .line 338
    :pswitch_2a
    invoke-virtual {v1, v4}, Ll0/d;->d(I)V

    .line 339
    iget-object v1, v1, Ll0/d;->w:Ll0/c;

    double-to-float v2, v2

    .line 340
    iput v2, v1, Ll0/c;->F:F

    goto :goto_42

    .line 341
    :pswitch_2b
    invoke-virtual {v1, v4}, Ll0/d;->d(I)V

    .line 342
    iget-object v1, v1, Ll0/d;->w:Ll0/c;

    double-to-float v2, v2

    .line 343
    iput v2, v1, Ll0/c;->E:F

    goto :goto_42

    :cond_92
    double-to-long v2, v2

    .line 344
    iput-wide v2, v1, Ll0/d;->u:J

    goto :goto_42

    .line 345
    :cond_93
    invoke-virtual {v1, v4}, Ll0/d;->d(I)V

    .line 346
    iget-object v1, v1, Ll0/d;->w:Ll0/c;

    double-to-int v2, v2

    .line 347
    iput v2, v1, Ll0/c;->R:I

    goto/16 :goto_42

    .line 348
    :goto_43
    iput v15, v7, Ll0/b;->e:I

    goto/16 :goto_35

    .line 349
    :cond_94
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Invalid element type "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v3, 0x0

    invoke-static {v3, v0}, Lo/D;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lo/D;

    move-result-object v0

    throw v0

    .line 350
    :cond_95
    iget-wide v2, v7, Ll0/b;->g:J

    long-to-int v2, v2

    invoke-virtual {v1, v4, v2, v0}, Le1/b;->i(IILT/p;)V

    const/4 v15, 0x0

    .line 351
    iput v15, v7, Ll0/b;->e:I

    goto/16 :goto_35

    :cond_96
    const/4 v15, 0x0

    .line 352
    iget-wide v2, v7, Ll0/b;->g:J

    const-wide/32 v5, 0x7fffffff

    cmp-long v5, v2, v5

    if-gtz v5, :cond_9f

    long-to-int v2, v2

    if-nez v2, :cond_97

    .line 353
    const-string v2, ""

    goto :goto_45

    .line 354
    :cond_97
    new-array v3, v2, [B

    .line 355
    invoke-interface {v0, v3, v15, v2}, LT/p;->readFully([BII)V

    :goto_44
    if-lez v2, :cond_98

    add-int/lit8 v5, v2, -0x1

    .line 356
    aget-byte v5, v3, v5

    if-nez v5, :cond_98

    add-int/lit8 v2, v2, -0x1

    goto :goto_44

    .line 357
    :cond_98
    new-instance v5, Ljava/lang/String;

    const/4 v15, 0x0

    invoke-direct {v5, v3, v15, v2}, Ljava/lang/String;-><init>([BII)V

    move-object v2, v5

    .line 358
    :goto_45
    iget-object v1, v1, Le1/b;->k:Ljava/lang/Object;

    check-cast v1, Ll0/d;

    const/16 v3, 0x86

    if-eq v4, v3, :cond_9e

    const/16 v3, 0x4282

    if-eq v4, v3, :cond_9c

    const/16 v3, 0x536e

    if-eq v4, v3, :cond_9b

    const v3, 0x22b59c

    if-eq v4, v3, :cond_99

    goto :goto_46

    .line 359
    :cond_99
    invoke-virtual {v1, v4}, Ll0/d;->d(I)V

    .line 360
    iget-object v1, v1, Ll0/d;->w:Ll0/c;

    .line 361
    iput-object v2, v1, Ll0/c;->X:Ljava/lang/String;

    :cond_9a
    :goto_46
    const/4 v15, 0x0

    goto :goto_47

    .line 362
    :cond_9b
    invoke-virtual {v1, v4}, Ll0/d;->d(I)V

    .line 363
    iget-object v1, v1, Ll0/d;->w:Ll0/c;

    .line 364
    iput-object v2, v1, Ll0/c;->a:Ljava/lang/String;

    goto :goto_46

    .line 365
    :cond_9c
    const-string v1, "webm"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_9a

    const-string v1, "matroska"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_9d

    goto :goto_46

    .line 366
    :cond_9d
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "DocType "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " not supported"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v3, 0x0

    invoke-static {v3, v0}, Lo/D;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lo/D;

    move-result-object v0

    throw v0

    .line 367
    :cond_9e
    invoke-virtual {v1, v4}, Ll0/d;->d(I)V

    .line 368
    iget-object v1, v1, Ll0/d;->w:Ll0/c;

    .line 369
    iput-object v2, v1, Ll0/c;->b:Ljava/lang/String;

    goto :goto_46

    .line 370
    :goto_47
    iput v15, v7, Ll0/b;->e:I

    goto/16 :goto_35

    .line 371
    :cond_9f
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "String element size: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-wide v1, v7, Ll0/b;->g:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v3, 0x0

    invoke-static {v3, v0}, Lo/D;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lo/D;

    move-result-object v0

    throw v0

    .line 372
    :cond_a0
    iget-wide v5, v7, Ll0/b;->g:J

    cmp-long v2, v5, v2

    if-gtz v2, :cond_a1

    long-to-int v2, v5

    .line 373
    invoke-virtual {v7, v0, v2}, Ll0/b;->a(LT/p;I)J

    move-result-wide v2

    invoke-virtual {v1, v2, v3, v4}, Le1/b;->m(JI)V

    const/4 v15, 0x0

    .line 374
    iput v15, v7, Ll0/b;->e:I

    goto/16 :goto_35

    .line 375
    :cond_a1
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Invalid integer size: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-wide v1, v7, Ll0/b;->g:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v3, 0x0

    invoke-static {v3, v0}, Lo/D;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lo/D;

    move-result-object v0

    throw v0

    .line 376
    :cond_a2
    invoke-interface {v0}, LT/p;->getPosition()J

    move-result-wide v4

    .line 377
    iget-wide v13, v7, Ll0/b;->g:J

    add-long/2addr v13, v4

    .line 378
    new-instance v1, Ll0/a;

    iget v8, v7, Ll0/b;->f:I

    invoke-direct {v1, v13, v14, v8}, Ll0/a;-><init>(JI)V

    invoke-virtual {v9, v1}, Ljava/util/ArrayDeque;->push(Ljava/lang/Object;)V

    .line 379
    iget-object v1, v7, Ll0/b;->d:Le1/b;

    iget v8, v7, Ll0/b;->f:I

    iget-wide v13, v7, Ll0/b;->g:J

    .line 380
    iget-object v1, v1, Le1/b;->k:Ljava/lang/Object;

    check-cast v1, Ll0/d;

    .line 381
    iget-object v9, v1, Ll0/d;->d0:LT/q;

    invoke-static {v9}, Lr/k;->h(Ljava/lang/Object;)V

    const/16 v6, 0xa0

    if-eq v8, v6, :cond_af

    const/16 v12, 0xae

    if-eq v8, v12, :cond_ae

    const/16 v6, 0xbb

    if-eq v8, v6, :cond_ad

    if-eq v8, v10, :cond_ac

    const/16 v6, 0x5035

    if-eq v8, v6, :cond_ab

    const/16 v6, 0x55d0

    if-eq v8, v6, :cond_aa

    const v6, 0x18538067

    if-eq v8, v6, :cond_a7

    if-eq v8, v3, :cond_a6

    if-eq v8, v2, :cond_a3

    goto :goto_48

    .line 382
    :cond_a3
    iget-boolean v2, v1, Ll0/d;->x:Z

    if-nez v2, :cond_a4

    .line 383
    iget-boolean v2, v1, Ll0/d;->d:Z

    if-eqz v2, :cond_a5

    iget-wide v2, v1, Ll0/d;->B:J

    cmp-long v2, v2, v20

    if-eqz v2, :cond_a5

    const/4 v15, 0x1

    .line 384
    iput-boolean v15, v1, Ll0/d;->A:Z

    :cond_a4
    :goto_48
    const/4 v15, 0x0

    goto/16 :goto_4a

    :cond_a5
    const/4 v15, 0x1

    .line 385
    iget-object v2, v1, Ll0/d;->d0:LT/q;

    new-instance v3, LT/t;

    iget-wide v4, v1, Ll0/d;->v:J

    invoke-direct {v3, v4, v5}, LT/t;-><init>(J)V

    invoke-interface {v2, v3}, LT/q;->s(LT/C;)V

    .line 386
    iput-boolean v15, v1, Ll0/d;->x:Z

    goto :goto_48

    .line 387
    :cond_a6
    new-instance v2, LE/B;

    const/4 v9, 0x5

    const/4 v15, 0x0

    invoke-direct {v2, v9, v15}, LE/B;-><init>(IZ)V

    iput-object v2, v1, Ll0/d;->E:LE/B;

    .line 388
    new-instance v2, LE/B;

    invoke-direct {v2, v9, v15}, LE/B;-><init>(IZ)V

    iput-object v2, v1, Ll0/d;->F:LE/B;

    goto :goto_48

    .line 389
    :cond_a7
    iget-wide v2, v1, Ll0/d;->s:J

    cmp-long v6, v2, v20

    if-eqz v6, :cond_a9

    cmp-long v2, v2, v4

    if-nez v2, :cond_a8

    goto :goto_49

    .line 390
    :cond_a8
    const-string v0, "Multiple Segment elements not supported"

    const/4 v3, 0x0

    invoke-static {v3, v0}, Lo/D;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lo/D;

    move-result-object v0

    throw v0

    .line 391
    :cond_a9
    :goto_49
    iput-wide v4, v1, Ll0/d;->s:J

    .line 392
    iput-wide v13, v1, Ll0/d;->r:J

    goto :goto_48

    .line 393
    :cond_aa
    invoke-virtual {v1, v8}, Ll0/d;->d(I)V

    .line 394
    iget-object v1, v1, Ll0/d;->w:Ll0/c;

    const/4 v15, 0x1

    .line 395
    iput-boolean v15, v1, Ll0/c;->y:Z

    goto :goto_48

    :cond_ab
    const/4 v15, 0x1

    .line 396
    invoke-virtual {v1, v8}, Ll0/d;->d(I)V

    .line 397
    iget-object v1, v1, Ll0/d;->w:Ll0/c;

    .line 398
    iput-boolean v15, v1, Ll0/c;->h:Z

    goto :goto_48

    :cond_ac
    const/4 v4, -0x1

    .line 399
    iput v4, v1, Ll0/d;->y:I

    move-wide/from16 v2, v20

    .line 400
    iput-wide v2, v1, Ll0/d;->z:J

    goto :goto_48

    :cond_ad
    const/4 v15, 0x0

    .line 401
    iput-boolean v15, v1, Ll0/d;->G:Z

    goto :goto_4a

    :cond_ae
    const/4 v4, -0x1

    const/4 v15, 0x0

    .line 402
    new-instance v2, Ll0/c;

    .line 403
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 404
    iput v4, v2, Ll0/c;->m:I

    .line 405
    iput v4, v2, Ll0/c;->n:I

    .line 406
    iput v4, v2, Ll0/c;->o:I

    .line 407
    iput v4, v2, Ll0/c;->p:I

    .line 408
    iput v4, v2, Ll0/c;->q:I

    .line 409
    iput v15, v2, Ll0/c;->r:I

    .line 410
    iput v4, v2, Ll0/c;->s:I

    const/4 v10, 0x0

    .line 411
    iput v10, v2, Ll0/c;->t:F

    .line 412
    iput v10, v2, Ll0/c;->u:F

    .line 413
    iput v10, v2, Ll0/c;->v:F

    const/4 v3, 0x0

    .line 414
    iput-object v3, v2, Ll0/c;->w:[B

    .line 415
    iput v4, v2, Ll0/c;->x:I

    .line 416
    iput-boolean v15, v2, Ll0/c;->y:Z

    .line 417
    iput v4, v2, Ll0/c;->z:I

    .line 418
    iput v4, v2, Ll0/c;->A:I

    .line 419
    iput v4, v2, Ll0/c;->B:I

    const/16 v3, 0x3e8

    .line 420
    iput v3, v2, Ll0/c;->C:I

    const/16 v3, 0xc8

    .line 421
    iput v3, v2, Ll0/c;->D:I

    move/from16 v3, v24

    .line 422
    iput v3, v2, Ll0/c;->E:F

    .line 423
    iput v3, v2, Ll0/c;->F:F

    .line 424
    iput v3, v2, Ll0/c;->G:F

    .line 425
    iput v3, v2, Ll0/c;->H:F

    .line 426
    iput v3, v2, Ll0/c;->I:F

    .line 427
    iput v3, v2, Ll0/c;->J:F

    .line 428
    iput v3, v2, Ll0/c;->K:F

    .line 429
    iput v3, v2, Ll0/c;->L:F

    .line 430
    iput v3, v2, Ll0/c;->M:F

    .line 431
    iput v3, v2, Ll0/c;->N:F

    const/4 v15, 0x1

    .line 432
    iput v15, v2, Ll0/c;->P:I

    const/4 v4, -0x1

    .line 433
    iput v4, v2, Ll0/c;->Q:I

    const/16 v3, 0x1f40

    .line 434
    iput v3, v2, Ll0/c;->R:I

    move-wide/from16 v3, v17

    .line 435
    iput-wide v3, v2, Ll0/c;->S:J

    .line 436
    iput-wide v3, v2, Ll0/c;->T:J

    .line 437
    iput-boolean v15, v2, Ll0/c;->W:Z

    .line 438
    const-string v3, "eng"

    iput-object v3, v2, Ll0/c;->X:Ljava/lang/String;

    .line 439
    iput-object v2, v1, Ll0/d;->w:Ll0/c;

    goto/16 :goto_48

    :cond_af
    move-wide/from16 v3, v17

    const/4 v15, 0x0

    .line 440
    iput-boolean v15, v1, Ll0/d;->S:Z

    .line 441
    iput-wide v3, v1, Ll0/d;->T:J

    .line 442
    :goto_4a
    iput v15, v7, Ll0/b;->e:I

    goto/16 :goto_35

    :goto_4b
    if-eqz v5, :cond_b1

    .line 443
    invoke-interface {v0}, LT/p;->getPosition()J

    move-result-wide v1

    move-object/from16 v3, p0

    .line 444
    iget-boolean v4, v3, Ll0/d;->A:Z

    if-eqz v4, :cond_b0

    .line 445
    iput-wide v1, v3, Ll0/d;->C:J

    .line 446
    iget-wide v0, v3, Ll0/d;->B:J

    move-object/from16 v2, p2

    iput-wide v0, v2, LT/s;->a:J

    .line 447
    iput-boolean v15, v3, Ll0/d;->A:Z

    const/16 v27, 0x1

    return v27

    :cond_b0
    move-object/from16 v2, p2

    const/16 v27, 0x1

    .line 448
    iget-boolean v1, v3, Ll0/d;->x:Z

    if-eqz v1, :cond_b2

    iget-wide v6, v3, Ll0/d;->C:J

    const-wide/16 v8, -0x1

    cmp-long v1, v6, v8

    if-eqz v1, :cond_b2

    .line 449
    iput-wide v6, v2, LT/s;->a:J

    .line 450
    iput-wide v8, v3, Ll0/d;->C:J

    return v27

    :cond_b1
    const/16 v27, 0x1

    move-object/from16 v3, p0

    move-object/from16 v2, p2

    :cond_b2
    move-object v0, v3

    const/4 v3, 0x0

    goto/16 :goto_0

    :cond_b3
    move-object/from16 v3, p0

    move-object/from16 v2, p2

    const/16 v27, 0x1

    .line 451
    iget-wide v4, v7, Ll0/b;->g:J

    long-to-int v1, v4

    invoke-interface {v0, v1}, LT/p;->q(I)V

    const/4 v15, 0x0

    .line 452
    iput v15, v7, Ll0/b;->e:I

    move-object v0, v3

    move v3, v15

    const/4 v6, -0x1

    goto/16 :goto_1

    :cond_b4
    move-object v3, v0

    if-nez v5, :cond_b7

    const/4 v0, 0x0

    .line 453
    :goto_4c
    iget-object v1, v3, Ll0/d;->c:Landroid/util/SparseArray;

    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    move-result v2

    if-ge v0, v2, :cond_b6

    .line 454
    invoke-virtual {v1, v0}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ll0/c;

    .line 455
    iget-object v2, v1, Ll0/c;->Y:LT/I;

    .line 456
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 457
    iget-object v2, v1, Ll0/c;->U:LT/J;

    if-eqz v2, :cond_b5

    .line 458
    iget-object v4, v1, Ll0/c;->Y:LT/I;

    iget-object v1, v1, Ll0/c;->j:LT/H;

    invoke-virtual {v2, v4, v1}, LT/J;->a(LT/I;LT/H;)V

    :cond_b5
    add-int/lit8 v0, v0, 0x1

    goto :goto_4c

    :cond_b6
    const/16 v26, -0x1

    return v26

    :cond_b7
    const/16 v23, 0x0

    return v23

    :sswitch_data_0
    .sparse-switch
        -0x7ce7f5de -> :sswitch_20
        -0x7ce7f3b0 -> :sswitch_1f
        -0x76567dc0 -> :sswitch_1e
        -0x6a615338 -> :sswitch_1d
        -0x672350af -> :sswitch_1c
        -0x585f4fce -> :sswitch_1b
        -0x585f4fcd -> :sswitch_1a
        -0x51dc40b2 -> :sswitch_19
        -0x37a9c464 -> :sswitch_18
        -0x2016c535 -> :sswitch_17
        -0x2016c4e5 -> :sswitch_16
        -0x19552dbd -> :sswitch_15
        -0x1538b2ba -> :sswitch_14
        0x3c02325 -> :sswitch_13
        0x3c02353 -> :sswitch_12
        0x3c030c5 -> :sswitch_11
        0x4e81333 -> :sswitch_10
        0x4e86155 -> :sswitch_f
        0x4e86156 -> :sswitch_e
        0x5e8da3e -> :sswitch_d
        0x1a8350d6 -> :sswitch_c
        0x2056f406 -> :sswitch_b
        0x25e26ee2 -> :sswitch_a
        0x2b45174d -> :sswitch_9
        0x2b453ce4 -> :sswitch_8
        0x2c0618eb -> :sswitch_7
        0x32fdf009 -> :sswitch_6
        0x3e4ca2d8 -> :sswitch_5
        0x54c61e47 -> :sswitch_4
        0x6bd6c624 -> :sswitch_3
        0x7446132a -> :sswitch_2
        0x7446b0a6 -> :sswitch_1
        0x744ad97d -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch

    :sswitch_data_1
    .sparse-switch
        -0x7ce7f5de -> :sswitch_41
        -0x7ce7f3b0 -> :sswitch_40
        -0x76567dc0 -> :sswitch_3f
        -0x6a615338 -> :sswitch_3e
        -0x672350af -> :sswitch_3d
        -0x585f4fce -> :sswitch_3c
        -0x585f4fcd -> :sswitch_3b
        -0x51dc40b2 -> :sswitch_3a
        -0x37a9c464 -> :sswitch_39
        -0x2016c535 -> :sswitch_38
        -0x2016c4e5 -> :sswitch_37
        -0x19552dbd -> :sswitch_36
        -0x1538b2ba -> :sswitch_35
        0x3c02325 -> :sswitch_34
        0x3c02353 -> :sswitch_33
        0x3c030c5 -> :sswitch_32
        0x4e81333 -> :sswitch_31
        0x4e86155 -> :sswitch_30
        0x4e86156 -> :sswitch_2f
        0x5e8da3e -> :sswitch_2e
        0x1a8350d6 -> :sswitch_2d
        0x2056f406 -> :sswitch_2c
        0x25e26ee2 -> :sswitch_2b
        0x2b45174d -> :sswitch_2a
        0x2b453ce4 -> :sswitch_29
        0x2c0618eb -> :sswitch_28
        0x32fdf009 -> :sswitch_27
        0x3e4ca2d8 -> :sswitch_26
        0x54c61e47 -> :sswitch_25
        0x6bd6c624 -> :sswitch_24
        0x7446132a -> :sswitch_23
        0x7446b0a6 -> :sswitch_22
        0x744ad97d -> :sswitch_21
    .end sparse-switch

    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_1e
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_1e
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_11
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch

    :sswitch_data_2
    .sparse-switch
        0x83 -> :sswitch_46
        0x86 -> :sswitch_45
        0x88 -> :sswitch_46
        0x9b -> :sswitch_46
        0x9f -> :sswitch_46
        0xa0 -> :sswitch_44
        0xa1 -> :sswitch_43
        0xa3 -> :sswitch_43
        0xa5 -> :sswitch_43
        0xa6 -> :sswitch_44
        0xae -> :sswitch_44
        0xb0 -> :sswitch_46
        0xb3 -> :sswitch_46
        0xb5 -> :sswitch_42
        0xb7 -> :sswitch_44
        0xba -> :sswitch_46
        0xbb -> :sswitch_44
        0xd7 -> :sswitch_46
        0xe0 -> :sswitch_44
        0xe1 -> :sswitch_44
        0xe7 -> :sswitch_46
        0xee -> :sswitch_46
        0xf1 -> :sswitch_46
        0xfb -> :sswitch_46
        0x41e4 -> :sswitch_44
        0x41e7 -> :sswitch_46
        0x41ed -> :sswitch_43
        0x4254 -> :sswitch_46
        0x4255 -> :sswitch_43
        0x4282 -> :sswitch_45
        0x4285 -> :sswitch_46
        0x42f7 -> :sswitch_46
        0x4489 -> :sswitch_42
        0x47e1 -> :sswitch_46
        0x47e2 -> :sswitch_43
        0x47e7 -> :sswitch_44
        0x47e8 -> :sswitch_46
        0x4dbb -> :sswitch_44
        0x5031 -> :sswitch_46
        0x5032 -> :sswitch_46
        0x5034 -> :sswitch_44
        0x5035 -> :sswitch_44
        0x536e -> :sswitch_45
        0x53ab -> :sswitch_43
        0x53ac -> :sswitch_46
        0x53b8 -> :sswitch_46
        0x54b0 -> :sswitch_46
        0x54b2 -> :sswitch_46
        0x54ba -> :sswitch_46
        0x55aa -> :sswitch_46
        0x55b0 -> :sswitch_44
        0x55b2 -> :sswitch_46
        0x55b9 -> :sswitch_46
        0x55ba -> :sswitch_46
        0x55bb -> :sswitch_46
        0x55bc -> :sswitch_46
        0x55bd -> :sswitch_46
        0x55d0 -> :sswitch_44
        0x55d1 -> :sswitch_42
        0x55d2 -> :sswitch_42
        0x55d3 -> :sswitch_42
        0x55d4 -> :sswitch_42
        0x55d5 -> :sswitch_42
        0x55d6 -> :sswitch_42
        0x55d7 -> :sswitch_42
        0x55d8 -> :sswitch_42
        0x55d9 -> :sswitch_42
        0x55da -> :sswitch_42
        0x55ee -> :sswitch_46
        0x56aa -> :sswitch_46
        0x56bb -> :sswitch_46
        0x6240 -> :sswitch_44
        0x6264 -> :sswitch_46
        0x63a2 -> :sswitch_43
        0x6d80 -> :sswitch_44
        0x75a1 -> :sswitch_44
        0x75a2 -> :sswitch_46
        0x7670 -> :sswitch_44
        0x7671 -> :sswitch_46
        0x7672 -> :sswitch_43
        0x7673 -> :sswitch_42
        0x7674 -> :sswitch_42
        0x7675 -> :sswitch_42
        0x22b59c -> :sswitch_45
        0x23e383 -> :sswitch_46
        0x2ad7b1 -> :sswitch_46
        0x114d9b74 -> :sswitch_44
        0x1549a966 -> :sswitch_44
        0x1654ae6b -> :sswitch_44
        0x18538067 -> :sswitch_44
        0x1a45dfa3 -> :sswitch_44
        0x1c53bb6b -> :sswitch_44
        0x1f43b675 -> :sswitch_44
    .end sparse-switch

    :pswitch_data_2
    .packed-switch 0x55d1
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
    .end packed-switch

    :pswitch_data_3
    .packed-switch 0x7673
        :pswitch_21
        :pswitch_20
        :pswitch_1f
    .end packed-switch
.end method

.method public final j(LT/p;I)V
    .locals 4

    .line 1
    iget-object v0, p0, Ll0/d;->i:Lr/o;

    .line 2
    .line 3
    iget v1, v0, Lr/o;->c:I

    .line 4
    .line 5
    if-lt v1, p2, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v1, v0, Lr/o;->a:[B

    .line 9
    .line 10
    array-length v2, v1

    .line 11
    if-ge v2, p2, :cond_1

    .line 12
    .line 13
    array-length v1, v1

    .line 14
    mul-int/lit8 v1, v1, 0x2

    .line 15
    .line 16
    invoke-static {v1, p2}, Ljava/lang/Math;->max(II)I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    invoke-virtual {v0, v1}, Lr/o;->b(I)V

    .line 21
    .line 22
    .line 23
    :cond_1
    iget-object v1, v0, Lr/o;->a:[B

    .line 24
    .line 25
    iget v2, v0, Lr/o;->c:I

    .line 26
    .line 27
    sub-int v3, p2, v2

    .line 28
    .line 29
    invoke-interface {p1, v1, v2, v3}, LT/p;->readFully([BII)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, p2}, Lr/o;->F(I)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public final k()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Ll0/d;->U:I

    .line 3
    .line 4
    iput v0, p0, Ll0/d;->V:I

    .line 5
    .line 6
    iput v0, p0, Ll0/d;->W:I

    .line 7
    .line 8
    iput-boolean v0, p0, Ll0/d;->X:Z

    .line 9
    .line 10
    iput-boolean v0, p0, Ll0/d;->Y:Z

    .line 11
    .line 12
    iput-boolean v0, p0, Ll0/d;->Z:Z

    .line 13
    .line 14
    iput v0, p0, Ll0/d;->a0:I

    .line 15
    .line 16
    iput-byte v0, p0, Ll0/d;->b0:B

    .line 17
    .line 18
    iput-boolean v0, p0, Ll0/d;->c0:Z

    .line 19
    .line 20
    iget-object v1, p0, Ll0/d;->l:Lr/o;

    .line 21
    .line 22
    invoke-virtual {v1, v0}, Lr/o;->D(I)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final l(J)J
    .locals 7

    .line 1
    iget-wide v2, p0, Ll0/d;->t:J

    .line 2
    .line 3
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    cmp-long v0, v2, v0

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    sget v0, Lr/w;->a:I

    .line 13
    .line 14
    sget-object v6, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    .line 15
    .line 16
    const-wide/16 v4, 0x3e8

    .line 17
    .line 18
    move-wide v0, p1

    .line 19
    invoke-static/range {v0 .. v6}, Lr/w;->R(JJJLjava/math/RoundingMode;)J

    .line 20
    .line 21
    .line 22
    move-result-wide p1

    .line 23
    return-wide p1

    .line 24
    :cond_0
    const-string p1, "Can\'t scale timecode prior to timecodeScale being set."

    .line 25
    .line 26
    const/4 p2, 0x0

    .line 27
    invoke-static {p2, p1}, Lo/D;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lo/D;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    throw p1
.end method

.method public final m(LT/p;Ll0/c;IZ)I
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move/from16 v3, p3

    .line 8
    .line 9
    const-string v4, "S_TEXT/UTF8"

    .line 10
    .line 11
    iget-object v5, v2, Ll0/c;->b:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v4

    .line 17
    if-eqz v4, :cond_0

    .line 18
    .line 19
    sget-object v2, Ll0/d;->e0:[B

    .line 20
    .line 21
    invoke-virtual {v0, v1, v2, v3}, Ll0/d;->n(LT/p;[BI)V

    .line 22
    .line 23
    .line 24
    iget v1, v0, Ll0/d;->V:I

    .line 25
    .line 26
    invoke-virtual {v0}, Ll0/d;->k()V

    .line 27
    .line 28
    .line 29
    return v1

    .line 30
    :cond_0
    const-string v4, "S_TEXT/ASS"

    .line 31
    .line 32
    iget-object v5, v2, Ll0/c;->b:Ljava/lang/String;

    .line 33
    .line 34
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    if-eqz v4, :cond_1

    .line 39
    .line 40
    sget-object v2, Ll0/d;->g0:[B

    .line 41
    .line 42
    invoke-virtual {v0, v1, v2, v3}, Ll0/d;->n(LT/p;[BI)V

    .line 43
    .line 44
    .line 45
    iget v1, v0, Ll0/d;->V:I

    .line 46
    .line 47
    invoke-virtual {v0}, Ll0/d;->k()V

    .line 48
    .line 49
    .line 50
    return v1

    .line 51
    :cond_1
    const-string v4, "S_TEXT/WEBVTT"

    .line 52
    .line 53
    iget-object v5, v2, Ll0/c;->b:Ljava/lang/String;

    .line 54
    .line 55
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v4

    .line 59
    if-eqz v4, :cond_2

    .line 60
    .line 61
    sget-object v2, Ll0/d;->h0:[B

    .line 62
    .line 63
    invoke-virtual {v0, v1, v2, v3}, Ll0/d;->n(LT/p;[BI)V

    .line 64
    .line 65
    .line 66
    iget v1, v0, Ll0/d;->V:I

    .line 67
    .line 68
    invoke-virtual {v0}, Ll0/d;->k()V

    .line 69
    .line 70
    .line 71
    return v1

    .line 72
    :cond_2
    iget-object v4, v2, Ll0/c;->Y:LT/I;

    .line 73
    .line 74
    iget-boolean v5, v0, Ll0/d;->X:Z

    .line 75
    .line 76
    iget-object v6, v0, Ll0/d;->l:Lr/o;

    .line 77
    .line 78
    const/4 v7, 0x4

    .line 79
    const/4 v8, 0x2

    .line 80
    const/4 v9, 0x1

    .line 81
    const/4 v10, 0x0

    .line 82
    if-nez v5, :cond_13

    .line 83
    .line 84
    iget-boolean v5, v2, Ll0/c;->h:Z

    .line 85
    .line 86
    iget-object v11, v0, Ll0/d;->i:Lr/o;

    .line 87
    .line 88
    if-eqz v5, :cond_e

    .line 89
    .line 90
    iget v5, v0, Ll0/d;->Q:I

    .line 91
    .line 92
    const v12, -0x40000001    # -1.9999999f

    .line 93
    .line 94
    .line 95
    and-int/2addr v5, v12

    .line 96
    iput v5, v0, Ll0/d;->Q:I

    .line 97
    .line 98
    iget-boolean v5, v0, Ll0/d;->Y:Z

    .line 99
    .line 100
    const/16 v12, 0x80

    .line 101
    .line 102
    if-nez v5, :cond_4

    .line 103
    .line 104
    iget-object v5, v11, Lr/o;->a:[B

    .line 105
    .line 106
    invoke-interface {v1, v5, v10, v9}, LT/p;->readFully([BII)V

    .line 107
    .line 108
    .line 109
    iget v5, v0, Ll0/d;->U:I

    .line 110
    .line 111
    add-int/2addr v5, v9

    .line 112
    iput v5, v0, Ll0/d;->U:I

    .line 113
    .line 114
    iget-object v5, v11, Lr/o;->a:[B

    .line 115
    .line 116
    aget-byte v5, v5, v10

    .line 117
    .line 118
    and-int/lit16 v13, v5, 0x80

    .line 119
    .line 120
    if-eq v13, v12, :cond_3

    .line 121
    .line 122
    iput-byte v5, v0, Ll0/d;->b0:B

    .line 123
    .line 124
    iput-boolean v9, v0, Ll0/d;->Y:Z

    .line 125
    .line 126
    goto :goto_0

    .line 127
    :cond_3
    const-string v1, "Extension bit is set in signal byte"

    .line 128
    .line 129
    const/4 v2, 0x0

    .line 130
    invoke-static {v2, v1}, Lo/D;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lo/D;

    .line 131
    .line 132
    .line 133
    move-result-object v1

    .line 134
    throw v1

    .line 135
    :cond_4
    :goto_0
    iget-byte v5, v0, Ll0/d;->b0:B

    .line 136
    .line 137
    and-int/lit8 v13, v5, 0x1

    .line 138
    .line 139
    if-ne v13, v9, :cond_f

    .line 140
    .line 141
    and-int/2addr v5, v8

    .line 142
    if-ne v5, v8, :cond_5

    .line 143
    .line 144
    move v5, v9

    .line 145
    goto :goto_1

    .line 146
    :cond_5
    move v5, v10

    .line 147
    :goto_1
    iget v13, v0, Ll0/d;->Q:I

    .line 148
    .line 149
    const/high16 v14, 0x40000000    # 2.0f

    .line 150
    .line 151
    or-int/2addr v13, v14

    .line 152
    iput v13, v0, Ll0/d;->Q:I

    .line 153
    .line 154
    iget-boolean v13, v0, Ll0/d;->c0:Z

    .line 155
    .line 156
    if-nez v13, :cond_7

    .line 157
    .line 158
    iget-object v13, v0, Ll0/d;->n:Lr/o;

    .line 159
    .line 160
    iget-object v14, v13, Lr/o;->a:[B

    .line 161
    .line 162
    const/16 v15, 0x8

    .line 163
    .line 164
    invoke-interface {v1, v14, v10, v15}, LT/p;->readFully([BII)V

    .line 165
    .line 166
    .line 167
    iget v14, v0, Ll0/d;->U:I

    .line 168
    .line 169
    add-int/2addr v14, v15

    .line 170
    iput v14, v0, Ll0/d;->U:I

    .line 171
    .line 172
    iput-boolean v9, v0, Ll0/d;->c0:Z

    .line 173
    .line 174
    iget-object v14, v11, Lr/o;->a:[B

    .line 175
    .line 176
    if-eqz v5, :cond_6

    .line 177
    .line 178
    goto :goto_2

    .line 179
    :cond_6
    move v12, v10

    .line 180
    :goto_2
    or-int/2addr v12, v15

    .line 181
    int-to-byte v12, v12

    .line 182
    aput-byte v12, v14, v10

    .line 183
    .line 184
    invoke-virtual {v11, v10}, Lr/o;->G(I)V

    .line 185
    .line 186
    .line 187
    invoke-interface {v4, v11, v9, v9}, LT/I;->c(Lr/o;II)V

    .line 188
    .line 189
    .line 190
    iget v12, v0, Ll0/d;->V:I

    .line 191
    .line 192
    add-int/2addr v12, v9

    .line 193
    iput v12, v0, Ll0/d;->V:I

    .line 194
    .line 195
    invoke-virtual {v13, v10}, Lr/o;->G(I)V

    .line 196
    .line 197
    .line 198
    invoke-interface {v4, v13, v15, v9}, LT/I;->c(Lr/o;II)V

    .line 199
    .line 200
    .line 201
    iget v12, v0, Ll0/d;->V:I

    .line 202
    .line 203
    add-int/2addr v12, v15

    .line 204
    iput v12, v0, Ll0/d;->V:I

    .line 205
    .line 206
    :cond_7
    if-eqz v5, :cond_f

    .line 207
    .line 208
    iget-boolean v5, v0, Ll0/d;->Z:Z

    .line 209
    .line 210
    if-nez v5, :cond_8

    .line 211
    .line 212
    iget-object v5, v11, Lr/o;->a:[B

    .line 213
    .line 214
    invoke-interface {v1, v5, v10, v9}, LT/p;->readFully([BII)V

    .line 215
    .line 216
    .line 217
    iget v5, v0, Ll0/d;->U:I

    .line 218
    .line 219
    add-int/2addr v5, v9

    .line 220
    iput v5, v0, Ll0/d;->U:I

    .line 221
    .line 222
    invoke-virtual {v11, v10}, Lr/o;->G(I)V

    .line 223
    .line 224
    .line 225
    invoke-virtual {v11}, Lr/o;->u()I

    .line 226
    .line 227
    .line 228
    move-result v5

    .line 229
    iput v5, v0, Ll0/d;->a0:I

    .line 230
    .line 231
    iput-boolean v9, v0, Ll0/d;->Z:Z

    .line 232
    .line 233
    :cond_8
    iget v5, v0, Ll0/d;->a0:I

    .line 234
    .line 235
    mul-int/2addr v5, v7

    .line 236
    invoke-virtual {v11, v5}, Lr/o;->D(I)V

    .line 237
    .line 238
    .line 239
    iget-object v12, v11, Lr/o;->a:[B

    .line 240
    .line 241
    invoke-interface {v1, v12, v10, v5}, LT/p;->readFully([BII)V

    .line 242
    .line 243
    .line 244
    iget v12, v0, Ll0/d;->U:I

    .line 245
    .line 246
    add-int/2addr v12, v5

    .line 247
    iput v12, v0, Ll0/d;->U:I

    .line 248
    .line 249
    iget v5, v0, Ll0/d;->a0:I

    .line 250
    .line 251
    div-int/2addr v5, v8

    .line 252
    add-int/2addr v5, v9

    .line 253
    int-to-short v5, v5

    .line 254
    mul-int/lit8 v12, v5, 0x6

    .line 255
    .line 256
    add-int/2addr v12, v8

    .line 257
    iget-object v13, v0, Ll0/d;->q:Ljava/nio/ByteBuffer;

    .line 258
    .line 259
    if-eqz v13, :cond_9

    .line 260
    .line 261
    invoke-virtual {v13}, Ljava/nio/Buffer;->capacity()I

    .line 262
    .line 263
    .line 264
    move-result v13

    .line 265
    if-ge v13, v12, :cond_a

    .line 266
    .line 267
    :cond_9
    invoke-static {v12}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 268
    .line 269
    .line 270
    move-result-object v13

    .line 271
    iput-object v13, v0, Ll0/d;->q:Ljava/nio/ByteBuffer;

    .line 272
    .line 273
    :cond_a
    iget-object v13, v0, Ll0/d;->q:Ljava/nio/ByteBuffer;

    .line 274
    .line 275
    invoke-virtual {v13, v10}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 276
    .line 277
    .line 278
    iget-object v13, v0, Ll0/d;->q:Ljava/nio/ByteBuffer;

    .line 279
    .line 280
    invoke-virtual {v13, v5}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 281
    .line 282
    .line 283
    move v5, v10

    .line 284
    move v13, v5

    .line 285
    :goto_3
    iget v14, v0, Ll0/d;->a0:I

    .line 286
    .line 287
    if-ge v5, v14, :cond_c

    .line 288
    .line 289
    invoke-virtual {v11}, Lr/o;->y()I

    .line 290
    .line 291
    .line 292
    move-result v14

    .line 293
    rem-int/lit8 v15, v5, 0x2

    .line 294
    .line 295
    if-nez v15, :cond_b

    .line 296
    .line 297
    iget-object v15, v0, Ll0/d;->q:Ljava/nio/ByteBuffer;

    .line 298
    .line 299
    sub-int v13, v14, v13

    .line 300
    .line 301
    int-to-short v13, v13

    .line 302
    invoke-virtual {v15, v13}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 303
    .line 304
    .line 305
    goto :goto_4

    .line 306
    :cond_b
    iget-object v15, v0, Ll0/d;->q:Ljava/nio/ByteBuffer;

    .line 307
    .line 308
    sub-int v13, v14, v13

    .line 309
    .line 310
    invoke-virtual {v15, v13}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 311
    .line 312
    .line 313
    :goto_4
    add-int/lit8 v5, v5, 0x1

    .line 314
    .line 315
    move v13, v14

    .line 316
    goto :goto_3

    .line 317
    :cond_c
    iget v5, v0, Ll0/d;->U:I

    .line 318
    .line 319
    sub-int v5, v3, v5

    .line 320
    .line 321
    sub-int/2addr v5, v13

    .line 322
    rem-int/2addr v14, v8

    .line 323
    if-ne v14, v9, :cond_d

    .line 324
    .line 325
    iget-object v13, v0, Ll0/d;->q:Ljava/nio/ByteBuffer;

    .line 326
    .line 327
    invoke-virtual {v13, v5}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 328
    .line 329
    .line 330
    goto :goto_5

    .line 331
    :cond_d
    iget-object v13, v0, Ll0/d;->q:Ljava/nio/ByteBuffer;

    .line 332
    .line 333
    int-to-short v5, v5

    .line 334
    invoke-virtual {v13, v5}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 335
    .line 336
    .line 337
    iget-object v5, v0, Ll0/d;->q:Ljava/nio/ByteBuffer;

    .line 338
    .line 339
    invoke-virtual {v5, v10}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 340
    .line 341
    .line 342
    :goto_5
    iget-object v5, v0, Ll0/d;->q:Ljava/nio/ByteBuffer;

    .line 343
    .line 344
    invoke-virtual {v5}, Ljava/nio/ByteBuffer;->array()[B

    .line 345
    .line 346
    .line 347
    move-result-object v5

    .line 348
    iget-object v13, v0, Ll0/d;->o:Lr/o;

    .line 349
    .line 350
    invoke-virtual {v13, v5, v12}, Lr/o;->E([BI)V

    .line 351
    .line 352
    .line 353
    invoke-interface {v4, v13, v12, v9}, LT/I;->c(Lr/o;II)V

    .line 354
    .line 355
    .line 356
    iget v5, v0, Ll0/d;->V:I

    .line 357
    .line 358
    add-int/2addr v5, v12

    .line 359
    iput v5, v0, Ll0/d;->V:I

    .line 360
    .line 361
    goto :goto_6

    .line 362
    :cond_e
    iget-object v5, v2, Ll0/c;->i:[B

    .line 363
    .line 364
    if-eqz v5, :cond_f

    .line 365
    .line 366
    array-length v12, v5

    .line 367
    invoke-virtual {v6, v5, v12}, Lr/o;->E([BI)V

    .line 368
    .line 369
    .line 370
    :cond_f
    :goto_6
    const-string v5, "A_OPUS"

    .line 371
    .line 372
    iget-object v12, v2, Ll0/c;->b:Ljava/lang/String;

    .line 373
    .line 374
    invoke-virtual {v5, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 375
    .line 376
    .line 377
    move-result v5

    .line 378
    if-eqz v5, :cond_10

    .line 379
    .line 380
    move/from16 v5, p4

    .line 381
    .line 382
    goto :goto_7

    .line 383
    :cond_10
    iget v5, v2, Ll0/c;->f:I

    .line 384
    .line 385
    if-lez v5, :cond_11

    .line 386
    .line 387
    move v5, v9

    .line 388
    goto :goto_7

    .line 389
    :cond_11
    move v5, v10

    .line 390
    :goto_7
    if-eqz v5, :cond_12

    .line 391
    .line 392
    iget v5, v0, Ll0/d;->Q:I

    .line 393
    .line 394
    const/high16 v12, 0x10000000

    .line 395
    .line 396
    or-int/2addr v5, v12

    .line 397
    iput v5, v0, Ll0/d;->Q:I

    .line 398
    .line 399
    iget-object v5, v0, Ll0/d;->p:Lr/o;

    .line 400
    .line 401
    invoke-virtual {v5, v10}, Lr/o;->D(I)V

    .line 402
    .line 403
    .line 404
    iget v5, v6, Lr/o;->c:I

    .line 405
    .line 406
    add-int/2addr v5, v3

    .line 407
    iget v12, v0, Ll0/d;->U:I

    .line 408
    .line 409
    sub-int/2addr v5, v12

    .line 410
    invoke-virtual {v11, v7}, Lr/o;->D(I)V

    .line 411
    .line 412
    .line 413
    iget-object v12, v11, Lr/o;->a:[B

    .line 414
    .line 415
    shr-int/lit8 v13, v5, 0x18

    .line 416
    .line 417
    and-int/lit16 v13, v13, 0xff

    .line 418
    .line 419
    int-to-byte v13, v13

    .line 420
    aput-byte v13, v12, v10

    .line 421
    .line 422
    shr-int/lit8 v13, v5, 0x10

    .line 423
    .line 424
    and-int/lit16 v13, v13, 0xff

    .line 425
    .line 426
    int-to-byte v13, v13

    .line 427
    aput-byte v13, v12, v9

    .line 428
    .line 429
    shr-int/lit8 v13, v5, 0x8

    .line 430
    .line 431
    and-int/lit16 v13, v13, 0xff

    .line 432
    .line 433
    int-to-byte v13, v13

    .line 434
    aput-byte v13, v12, v8

    .line 435
    .line 436
    and-int/lit16 v5, v5, 0xff

    .line 437
    .line 438
    int-to-byte v5, v5

    .line 439
    const/4 v13, 0x3

    .line 440
    aput-byte v5, v12, v13

    .line 441
    .line 442
    invoke-interface {v4, v11, v7, v8}, LT/I;->c(Lr/o;II)V

    .line 443
    .line 444
    .line 445
    iget v5, v0, Ll0/d;->V:I

    .line 446
    .line 447
    add-int/2addr v5, v7

    .line 448
    iput v5, v0, Ll0/d;->V:I

    .line 449
    .line 450
    :cond_12
    iput-boolean v9, v0, Ll0/d;->X:Z

    .line 451
    .line 452
    :cond_13
    iget v5, v6, Lr/o;->c:I

    .line 453
    .line 454
    add-int/2addr v3, v5

    .line 455
    const-string v5, "V_MPEG4/ISO/AVC"

    .line 456
    .line 457
    iget-object v11, v2, Ll0/c;->b:Ljava/lang/String;

    .line 458
    .line 459
    invoke-virtual {v5, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 460
    .line 461
    .line 462
    move-result v5

    .line 463
    if-nez v5, :cond_18

    .line 464
    .line 465
    const-string v5, "V_MPEGH/ISO/HEVC"

    .line 466
    .line 467
    iget-object v11, v2, Ll0/c;->b:Ljava/lang/String;

    .line 468
    .line 469
    invoke-virtual {v5, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 470
    .line 471
    .line 472
    move-result v5

    .line 473
    if-eqz v5, :cond_14

    .line 474
    .line 475
    goto :goto_b

    .line 476
    :cond_14
    iget-object v5, v2, Ll0/c;->U:LT/J;

    .line 477
    .line 478
    if-eqz v5, :cond_16

    .line 479
    .line 480
    iget v5, v6, Lr/o;->c:I

    .line 481
    .line 482
    if-nez v5, :cond_15

    .line 483
    .line 484
    goto :goto_8

    .line 485
    :cond_15
    move v9, v10

    .line 486
    :goto_8
    invoke-static {v9}, Lr/k;->g(Z)V

    .line 487
    .line 488
    .line 489
    iget-object v5, v2, Ll0/c;->U:LT/J;

    .line 490
    .line 491
    invoke-virtual {v5, v1}, LT/J;->c(LT/p;)V

    .line 492
    .line 493
    .line 494
    :cond_16
    :goto_9
    iget v5, v0, Ll0/d;->U:I

    .line 495
    .line 496
    if-ge v5, v3, :cond_1c

    .line 497
    .line 498
    sub-int v5, v3, v5

    .line 499
    .line 500
    invoke-virtual {v6}, Lr/o;->a()I

    .line 501
    .line 502
    .line 503
    move-result v8

    .line 504
    if-lez v8, :cond_17

    .line 505
    .line 506
    invoke-static {v5, v8}, Ljava/lang/Math;->min(II)I

    .line 507
    .line 508
    .line 509
    move-result v5

    .line 510
    invoke-interface {v4, v6, v5, v10}, LT/I;->c(Lr/o;II)V

    .line 511
    .line 512
    .line 513
    goto :goto_a

    .line 514
    :cond_17
    invoke-interface {v4, v1, v5, v10}, LT/I;->b(Lo/g;IZ)I

    .line 515
    .line 516
    .line 517
    move-result v5

    .line 518
    :goto_a
    iget v8, v0, Ll0/d;->U:I

    .line 519
    .line 520
    add-int/2addr v8, v5

    .line 521
    iput v8, v0, Ll0/d;->U:I

    .line 522
    .line 523
    iget v8, v0, Ll0/d;->V:I

    .line 524
    .line 525
    add-int/2addr v8, v5

    .line 526
    iput v8, v0, Ll0/d;->V:I

    .line 527
    .line 528
    goto :goto_9

    .line 529
    :cond_18
    :goto_b
    iget-object v5, v0, Ll0/d;->h:Lr/o;

    .line 530
    .line 531
    iget-object v11, v5, Lr/o;->a:[B

    .line 532
    .line 533
    aput-byte v10, v11, v10

    .line 534
    .line 535
    aput-byte v10, v11, v9

    .line 536
    .line 537
    aput-byte v10, v11, v8

    .line 538
    .line 539
    iget v8, v2, Ll0/c;->Z:I

    .line 540
    .line 541
    rsub-int/lit8 v9, v8, 0x4

    .line 542
    .line 543
    :goto_c
    iget v12, v0, Ll0/d;->U:I

    .line 544
    .line 545
    if-ge v12, v3, :cond_1c

    .line 546
    .line 547
    iget v12, v0, Ll0/d;->W:I

    .line 548
    .line 549
    if-nez v12, :cond_1a

    .line 550
    .line 551
    invoke-virtual {v6}, Lr/o;->a()I

    .line 552
    .line 553
    .line 554
    move-result v12

    .line 555
    invoke-static {v8, v12}, Ljava/lang/Math;->min(II)I

    .line 556
    .line 557
    .line 558
    move-result v12

    .line 559
    add-int v13, v9, v12

    .line 560
    .line 561
    sub-int v14, v8, v12

    .line 562
    .line 563
    invoke-interface {v1, v11, v13, v14}, LT/p;->readFully([BII)V

    .line 564
    .line 565
    .line 566
    if-lez v12, :cond_19

    .line 567
    .line 568
    invoke-virtual {v6, v11, v9, v12}, Lr/o;->f([BII)V

    .line 569
    .line 570
    .line 571
    :cond_19
    iget v12, v0, Ll0/d;->U:I

    .line 572
    .line 573
    add-int/2addr v12, v8

    .line 574
    iput v12, v0, Ll0/d;->U:I

    .line 575
    .line 576
    invoke-virtual {v5, v10}, Lr/o;->G(I)V

    .line 577
    .line 578
    .line 579
    invoke-virtual {v5}, Lr/o;->y()I

    .line 580
    .line 581
    .line 582
    move-result v12

    .line 583
    iput v12, v0, Ll0/d;->W:I

    .line 584
    .line 585
    iget-object v12, v0, Ll0/d;->g:Lr/o;

    .line 586
    .line 587
    invoke-virtual {v12, v10}, Lr/o;->G(I)V

    .line 588
    .line 589
    .line 590
    invoke-interface {v4, v12, v7, v10}, LT/I;->c(Lr/o;II)V

    .line 591
    .line 592
    .line 593
    iget v12, v0, Ll0/d;->V:I

    .line 594
    .line 595
    add-int/2addr v12, v7

    .line 596
    iput v12, v0, Ll0/d;->V:I

    .line 597
    .line 598
    goto :goto_c

    .line 599
    :cond_1a
    invoke-virtual {v6}, Lr/o;->a()I

    .line 600
    .line 601
    .line 602
    move-result v13

    .line 603
    if-lez v13, :cond_1b

    .line 604
    .line 605
    invoke-static {v12, v13}, Ljava/lang/Math;->min(II)I

    .line 606
    .line 607
    .line 608
    move-result v12

    .line 609
    invoke-interface {v4, v6, v12, v10}, LT/I;->c(Lr/o;II)V

    .line 610
    .line 611
    .line 612
    goto :goto_d

    .line 613
    :cond_1b
    invoke-interface {v4, v1, v12, v10}, LT/I;->b(Lo/g;IZ)I

    .line 614
    .line 615
    .line 616
    move-result v12

    .line 617
    :goto_d
    iget v13, v0, Ll0/d;->U:I

    .line 618
    .line 619
    add-int/2addr v13, v12

    .line 620
    iput v13, v0, Ll0/d;->U:I

    .line 621
    .line 622
    iget v13, v0, Ll0/d;->V:I

    .line 623
    .line 624
    add-int/2addr v13, v12

    .line 625
    iput v13, v0, Ll0/d;->V:I

    .line 626
    .line 627
    iget v13, v0, Ll0/d;->W:I

    .line 628
    .line 629
    sub-int/2addr v13, v12

    .line 630
    iput v13, v0, Ll0/d;->W:I

    .line 631
    .line 632
    goto :goto_c

    .line 633
    :cond_1c
    const-string v1, "A_VORBIS"

    .line 634
    .line 635
    iget-object v2, v2, Ll0/c;->b:Ljava/lang/String;

    .line 636
    .line 637
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 638
    .line 639
    .line 640
    move-result v1

    .line 641
    if-eqz v1, :cond_1d

    .line 642
    .line 643
    iget-object v1, v0, Ll0/d;->j:Lr/o;

    .line 644
    .line 645
    invoke-virtual {v1, v10}, Lr/o;->G(I)V

    .line 646
    .line 647
    .line 648
    invoke-interface {v4, v1, v7, v10}, LT/I;->c(Lr/o;II)V

    .line 649
    .line 650
    .line 651
    iget v1, v0, Ll0/d;->V:I

    .line 652
    .line 653
    add-int/2addr v1, v7

    .line 654
    iput v1, v0, Ll0/d;->V:I

    .line 655
    .line 656
    :cond_1d
    iget v1, v0, Ll0/d;->V:I

    .line 657
    .line 658
    invoke-virtual {v0}, Ll0/d;->k()V

    .line 659
    .line 660
    .line 661
    return v1
.end method

.method public final n(LT/p;[BI)V
    .locals 5

    .line 1
    array-length v0, p2

    .line 2
    add-int/2addr v0, p3

    .line 3
    iget-object v1, p0, Ll0/d;->m:Lr/o;

    .line 4
    .line 5
    iget-object v2, v1, Lr/o;->a:[B

    .line 6
    .line 7
    array-length v3, v2

    .line 8
    const/4 v4, 0x0

    .line 9
    if-ge v3, v0, :cond_0

    .line 10
    .line 11
    add-int v2, v0, p3

    .line 12
    .line 13
    invoke-static {p2, v2}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    array-length v3, v2

    .line 21
    invoke-virtual {v1, v2, v3}, Lr/o;->E([BI)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    array-length v3, p2

    .line 26
    invoke-static {p2, v4, v2, v4, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iget-object v2, v1, Lr/o;->a:[B

    .line 30
    .line 31
    array-length p2, p2

    .line 32
    invoke-interface {p1, v2, p2, p3}, LT/p;->readFully([BII)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1, v4}, Lr/o;->G(I)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1, v0}, Lr/o;->F(I)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public final release()V
    .locals 0

    .line 1
    return-void
.end method
