import test from 'node:test';
import assert from 'node:assert/strict';
import { createCreatorOS } from '../src/store.js';

test('filters AI tools by category and tag', () => {
  const os = createCreatorOS();
  os.addTool({ name: 'A', category: 'Coding', tags: ['cli'] });
  os.addTool({ name: 'B', category: 'Design', tags: ['ui'] });
  assert.equal(os.listTools({ category: 'Coding' }).length, 1);
  assert.equal(os.listTools({ tag: 'ui' })[0].name, 'B');
});

test('aggregates confirmed and pending affiliate earnings', () => {
  const os = createCreatorOS();
  os.recordEarning({ program: 'P1', amount: 100, status: 'confirmed' });
  os.recordEarning({ program: 'P2', amount: 50, status: 'pending' });
  assert.deepEqual(os.summarizeEarnings(), { confirmed: 100, pending: 50, total: 150 });
});

test('tracks sponsor pipeline transitions and value', () => {
  const os = createCreatorOS();
  const s = os.addSponsor({ brand: 'BrandX', stage: 'lead', rate: 800 });
  assert.equal(os.pipelineValue(), 0);
  os.updateSponsorStage(s.id, 'signed');
  assert.equal(os.pipelineValue(), 800);
});
