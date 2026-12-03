.class public abstract LM1/e;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LM1/k;

.field public static final b:I

.field public static final c:I

.field public static final d:LP1/x;

.field public static final e:LP1/x;

.field public static final f:LP1/x;

.field public static final g:LP1/x;

.field public static final h:LP1/x;

.field public static final i:LP1/x;

.field public static final j:LP1/x;

.field public static final k:LP1/x;

.field public static final l:LP1/x;

.field public static final m:LP1/x;

.field public static final n:LP1/x;

.field public static final o:LP1/x;

.field public static final p:LP1/x;

.field public static final q:LP1/x;

.field public static final r:LP1/x;

.field public static final s:LP1/x;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, LM1/k;

    .line 2
    .line 3
    const/4 v4, 0x0

    .line 4
    const/4 v5, 0x0

    .line 5
    const-wide/16 v1, -0x1

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct/range {v0 .. v5}, LM1/k;-><init>(JLM1/k;LM1/c;I)V

    .line 9
    .line 10
    .line 11
    sput-object v0, LM1/e;->a:LM1/k;

    .line 12
    .line 13
    const/16 v0, 0x20

    .line 14
    .line 15
    const/16 v1, 0xc

    .line 16
    .line 17
    const-string v2, "kotlinx.coroutines.bufferedChannel.segmentSize"

    .line 18
    .line 19
    invoke-static {v0, v1, v2}, LP1/a;->i(IILjava/lang/String;)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    sput v0, LM1/e;->b:I

    .line 24
    .line 25
    const-string v0, "kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations"

    .line 26
    .line 27
    const/16 v2, 0x2710

    .line 28
    .line 29
    invoke-static {v2, v1, v0}, LP1/a;->i(IILjava/lang/String;)I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    sput v0, LM1/e;->c:I

    .line 34
    .line 35
    new-instance v0, LP1/x;

    .line 36
    .line 37
    const-string v1, "BUFFERED"

    .line 38
    .line 39
    const/4 v2, 0x0

    .line 40
    invoke-direct {v0, v1, v2}, LP1/x;-><init>(Ljava/lang/String;I)V

    .line 41
    .line 42
    .line 43
    sput-object v0, LM1/e;->d:LP1/x;

    .line 44
    .line 45
    new-instance v0, LP1/x;

    .line 46
    .line 47
    const-string v1, "SHOULD_BUFFER"

    .line 48
    .line 49
    invoke-direct {v0, v1, v2}, LP1/x;-><init>(Ljava/lang/String;I)V

    .line 50
    .line 51
    .line 52
    sput-object v0, LM1/e;->e:LP1/x;

    .line 53
    .line 54
    new-instance v0, LP1/x;

    .line 55
    .line 56
    const-string v1, "S_RESUMING_BY_RCV"

    .line 57
    .line 58
    invoke-direct {v0, v1, v2}, LP1/x;-><init>(Ljava/lang/String;I)V

    .line 59
    .line 60
    .line 61
    sput-object v0, LM1/e;->f:LP1/x;

    .line 62
    .line 63
    new-instance v0, LP1/x;

    .line 64
    .line 65
    const-string v1, "RESUMING_BY_EB"

    .line 66
    .line 67
    invoke-direct {v0, v1, v2}, LP1/x;-><init>(Ljava/lang/String;I)V

    .line 68
    .line 69
    .line 70
    sput-object v0, LM1/e;->g:LP1/x;

    .line 71
    .line 72
    new-instance v0, LP1/x;

    .line 73
    .line 74
    const-string v1, "POISONED"

    .line 75
    .line 76
    invoke-direct {v0, v1, v2}, LP1/x;-><init>(Ljava/lang/String;I)V

    .line 77
    .line 78
    .line 79
    sput-object v0, LM1/e;->h:LP1/x;

    .line 80
    .line 81
    new-instance v0, LP1/x;

    .line 82
    .line 83
    const-string v1, "DONE_RCV"

    .line 84
    .line 85
    invoke-direct {v0, v1, v2}, LP1/x;-><init>(Ljava/lang/String;I)V

    .line 86
    .line 87
    .line 88
    sput-object v0, LM1/e;->i:LP1/x;

    .line 89
    .line 90
    new-instance v0, LP1/x;

    .line 91
    .line 92
    const-string v1, "INTERRUPTED_SEND"

    .line 93
    .line 94
    invoke-direct {v0, v1, v2}, LP1/x;-><init>(Ljava/lang/String;I)V

    .line 95
    .line 96
    .line 97
    sput-object v0, LM1/e;->j:LP1/x;

    .line 98
    .line 99
    new-instance v0, LP1/x;

    .line 100
    .line 101
    const-string v1, "INTERRUPTED_RCV"

    .line 102
    .line 103
    invoke-direct {v0, v1, v2}, LP1/x;-><init>(Ljava/lang/String;I)V

    .line 104
    .line 105
    .line 106
    sput-object v0, LM1/e;->k:LP1/x;

    .line 107
    .line 108
    new-instance v0, LP1/x;

    .line 109
    .line 110
    const-string v1, "CHANNEL_CLOSED"

    .line 111
    .line 112
    invoke-direct {v0, v1, v2}, LP1/x;-><init>(Ljava/lang/String;I)V

    .line 113
    .line 114
    .line 115
    sput-object v0, LM1/e;->l:LP1/x;

    .line 116
    .line 117
    new-instance v0, LP1/x;

    .line 118
    .line 119
    const-string v1, "SUSPEND"

    .line 120
    .line 121
    invoke-direct {v0, v1, v2}, LP1/x;-><init>(Ljava/lang/String;I)V

    .line 122
    .line 123
    .line 124
    sput-object v0, LM1/e;->m:LP1/x;

    .line 125
    .line 126
    new-instance v0, LP1/x;

    .line 127
    .line 128
    const-string v1, "SUSPEND_NO_WAITER"

    .line 129
    .line 130
    invoke-direct {v0, v1, v2}, LP1/x;-><init>(Ljava/lang/String;I)V

    .line 131
    .line 132
    .line 133
    sput-object v0, LM1/e;->n:LP1/x;

    .line 134
    .line 135
    new-instance v0, LP1/x;

    .line 136
    .line 137
    const-string v1, "FAILED"

    .line 138
    .line 139
    invoke-direct {v0, v1, v2}, LP1/x;-><init>(Ljava/lang/String;I)V

    .line 140
    .line 141
    .line 142
    sput-object v0, LM1/e;->o:LP1/x;

    .line 143
    .line 144
    new-instance v0, LP1/x;

    .line 145
    .line 146
    const-string v1, "NO_RECEIVE_RESULT"

    .line 147
    .line 148
    invoke-direct {v0, v1, v2}, LP1/x;-><init>(Ljava/lang/String;I)V

    .line 149
    .line 150
    .line 151
    sput-object v0, LM1/e;->p:LP1/x;

    .line 152
    .line 153
    new-instance v0, LP1/x;

    .line 154
    .line 155
    const-string v1, "CLOSE_HANDLER_CLOSED"

    .line 156
    .line 157
    invoke-direct {v0, v1, v2}, LP1/x;-><init>(Ljava/lang/String;I)V

    .line 158
    .line 159
    .line 160
    sput-object v0, LM1/e;->q:LP1/x;

    .line 161
    .line 162
    new-instance v0, LP1/x;

    .line 163
    .line 164
    const-string v1, "CLOSE_HANDLER_INVOKED"

    .line 165
    .line 166
    invoke-direct {v0, v1, v2}, LP1/x;-><init>(Ljava/lang/String;I)V

    .line 167
    .line 168
    .line 169
    sput-object v0, LM1/e;->r:LP1/x;

    .line 170
    .line 171
    new-instance v0, LP1/x;

    .line 172
    .line 173
    const-string v1, "NO_CLOSE_CAUSE"

    .line 174
    .line 175
    invoke-direct {v0, v1, v2}, LP1/x;-><init>(Ljava/lang/String;I)V

    .line 176
    .line 177
    .line 178
    sput-object v0, LM1/e;->s:LP1/x;

    .line 179
    .line 180
    return-void
.end method

.method public static final a(LK1/d;Ljava/lang/Object;LP1/q;)Z
    .locals 5

    .line 1
    check-cast p0, LK1/e;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    sget-object p2, LK1/t;->a:LP1/x;

    .line 7
    .line 8
    sget-object v0, LK1/e;->p:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 9
    .line 10
    :goto_0
    invoke-virtual {v0, p0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    instance-of v2, v1, LK1/W;

    .line 15
    .line 16
    const/4 v3, 0x1

    .line 17
    const/4 v4, 0x0

    .line 18
    if-eqz v2, :cond_3

    .line 19
    .line 20
    iget v2, p0, LK1/x;->l:I

    .line 21
    .line 22
    instance-of v4, p1, LK1/k;

    .line 23
    .line 24
    if-eqz v4, :cond_0

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_0
    if-eq v2, v3, :cond_1

    .line 28
    .line 29
    const/4 v4, 0x2

    .line 30
    :cond_1
    :goto_1
    invoke-virtual {v0, p0, v1, p1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    invoke-virtual {p0}, LK1/e;->q()Z

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-nez p1, :cond_4

    .line 41
    .line 42
    invoke-virtual {p0}, LK1/e;->l()V

    .line 43
    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_2
    invoke-virtual {v0, p0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    if-eq v2, v1, :cond_1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_3
    move-object p2, v4

    .line 54
    :cond_4
    :goto_2
    if-eqz p2, :cond_5

    .line 55
    .line 56
    iget p1, p0, LK1/x;->l:I

    .line 57
    .line 58
    invoke-virtual {p0, p1}, LK1/e;->m(I)V

    .line 59
    .line 60
    .line 61
    return v3

    .line 62
    :cond_5
    const/4 p0, 0x0

    .line 63
    return p0
.end method
