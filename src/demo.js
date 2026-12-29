import { createCreatorOS } from './store.js';

const os = createCreatorOS();
os.addTool({ name: 'Example Tool', category: 'Video', tags: ['editing', 'ai'] });
os.recordEarning({ program: 'Sample Affiliate', amount: 120, status: 'confirmed', month: '2026-12' });
const sp = os.addSponsor({ brand: 'Demo Brand', stage: 'pitched', rate: 500 });
os.updateSponsorStage(sp.id, 'signed');
console.log('Tools:', os.listTools({ category: 'Video' }));
console.log('Earnings:', os.summarizeEarnings());
console.log('Signed pipeline value:', os.pipelineValue());
