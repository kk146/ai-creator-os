export function createCreatorOS() {
  const tools = [];
  const earnings = [];
  const content = [];
  const sponsors = [];

  return {
    addTool(tool) {
      const item = { id: 'tool-' + (tools.length + 1), tags: [], ...tool };
      tools.push(item);
      return item;
    },
    listTools({ category, tag } = {}) {
      return tools.filter((t) =>
        (!category || t.category === category) &&
        (!tag || t.tags.includes(tag)),
      );
    },
    recordEarning({ program, amount, currency = 'USD', status = 'confirmed', month }) {
      if (amount < 0) throw new Error('Earning amount cannot be negative');
      const item = { id: 'earn-' + (earnings.length + 1), program, amount, currency, status, month };
      earnings.push(item);
      return item;
    },
    summarizeEarnings({ currency = 'USD' } = {}) {
      return earnings
        .filter((e) => e.currency === currency)
        .reduce(
          (acc, e) => {
            acc[e.status] = (acc[e.status] ?? 0) + e.amount;
            acc.total += e.amount;
            return acc;
          },
          { confirmed: 0, pending: 0, total: 0 },
        );
    },
    planContent({ title, channel, scheduledDate, status = 'idea' }) {
      const item = { id: 'cnt-' + (content.length + 1), title, channel, scheduledDate, status };
      content.push(item);
      return item;
    },
    listContent({ channel } = {}) {
      return content.filter((c) => !channel || c.channel === channel);
    },
    addSponsor({ brand, stage = 'lead', rate = 0 }) {
      const allowed = ['lead', 'pitched', 'negotiated', 'signed', 'delivered'];
      if (!allowed.includes(stage)) throw new Error('Invalid sponsor stage: ' + stage);
      const item = { id: 'sp-' + (sponsors.length + 1), brand, stage, rate };
      sponsors.push(item);
      return item;
    },
    updateSponsorStage(id, stage) {
      const allowed = ['lead', 'pitched', 'negotiated', 'signed', 'delivered'];
      if (!allowed.includes(stage)) throw new Error('Invalid sponsor stage: ' + stage);
      const sp = sponsors.find((s) => s.id === id);
      if (!sp) throw new Error('Sponsor not found: ' + id);
      sp.stage = stage;
      return sp;
    },
    pipelineValue() {
      return sponsors
        .filter((s) => s.stage === 'signed' || s.stage === 'delivered')
        .reduce((sum, s) => sum + s.rate, 0);
    },
  };
}
